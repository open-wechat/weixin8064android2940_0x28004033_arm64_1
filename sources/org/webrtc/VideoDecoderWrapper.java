package org.webrtc;

import org.webrtc.VideoDecoder;

/* loaded from: classes15.dex */
class VideoDecoderWrapper {
    public static VideoDecoder.Callback createDecoderCallback(final long j16) {
        return new VideoDecoder.Callback() { // from class: org.webrtc.VideoDecoderWrapper$$a
            @Override // org.webrtc.VideoDecoder.Callback
            public final void onDecodedFrame(VideoFrame videoFrame, Integer num, Integer num2) {
                VideoDecoderWrapper.nativeOnDecodedFrame(j16, videoFrame, num, num2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnDecodedFrame(long j16, VideoFrame videoFrame, Integer num, Integer num2);
}
