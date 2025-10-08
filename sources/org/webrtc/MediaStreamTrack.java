package org.webrtc;

/* loaded from: classes6.dex */
public class MediaStreamTrack {
    public static final String AUDIO_TRACK_KIND = "audio";
    public static final String VIDEO_TRACK_KIND = "video";
    private long nativeTrack;

    public enum MediaType {
        MEDIA_TYPE_AUDIO(0),
        MEDIA_TYPE_VIDEO(1);

        private final int nativeIndex;

        MediaType(int i16) {
            this.nativeIndex = i16;
        }

        public static MediaType fromNativeIndex(int i16) {
            for (MediaType mediaType : values()) {
                if (mediaType.getNative() == i16) {
                    return mediaType;
                }
            }
            throw new IllegalArgumentException("Unknown native media type: " + i16);
        }

        public int getNative() {
            return this.nativeIndex;
        }
    }

    public enum State {
        LIVE,
        ENDED;

        public static State fromNativeIndex(int i16) {
            return values()[i16];
        }
    }

    public MediaStreamTrack(long j16) {
        if (j16 == 0) {
            throw new IllegalArgumentException("nativeTrack may not be null");
        }
        this.nativeTrack = j16;
    }

    private void checkMediaStreamTrackExists() {
        if (this.nativeTrack == 0) {
            throw new IllegalStateException("MediaStreamTrack has been disposed.");
        }
    }

    public static MediaStreamTrack createMediaStreamTrack(long j16) {
        if (j16 == 0) {
            return null;
        }
        String strNativeGetKind = nativeGetKind(j16);
        if (strNativeGetKind.equals("audio")) {
            return new AudioTrack(j16);
        }
        if (strNativeGetKind.equals("video")) {
            return new VideoTrack(j16);
        }
        return null;
    }

    private static native boolean nativeGetEnabled(long j16);

    private static native String nativeGetId(long j16);

    private static native String nativeGetKind(long j16);

    private static native State nativeGetState(long j16);

    private static native boolean nativeSetEnabled(long j16, boolean z16);

    public void dispose() {
        checkMediaStreamTrackExists();
        JniCommon.nativeReleaseRef(this.nativeTrack);
        this.nativeTrack = 0L;
    }

    public boolean enabled() {
        checkMediaStreamTrackExists();
        return nativeGetEnabled(this.nativeTrack);
    }

    public long getNativeMediaStreamTrack() {
        checkMediaStreamTrackExists();
        return this.nativeTrack;
    }

    public String id() {
        checkMediaStreamTrackExists();
        return nativeGetId(this.nativeTrack);
    }

    public String kind() {
        checkMediaStreamTrackExists();
        return nativeGetKind(this.nativeTrack);
    }

    public boolean setEnabled(boolean z16) {
        checkMediaStreamTrackExists();
        return nativeSetEnabled(this.nativeTrack, z16);
    }

    public State state() {
        checkMediaStreamTrackExists();
        return nativeGetState(this.nativeTrack);
    }
}
