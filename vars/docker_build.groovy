def call(String ProjectName, String ImageTag, String DockerHubUser, String DockerfilePath, String BuildContext) {
    sh """
        docker build \
            -f ${DockerfilePath} \
            -t ${DockerHubUser}/${ProjectName}:${ImageTag} \
            ${BuildContext}
    """
}