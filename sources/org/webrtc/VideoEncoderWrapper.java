package org.webrtc;

import org.webrtc.VideoEncoder;

/* loaded from: classes13.dex */
class VideoEncoderWrapper {
    public static VideoEncoder.Callback createEncoderCallback(final long j16) {
        return new VideoEncoder.Callback() { // from class: org.webrtc.VideoEncoderWrapper$$a
            @Override // org.webrtc.VideoEncoder.Callback
            public final void onEncodedFrame(EncodedImage encodedImage, VideoEncoder.CodecSpecificInfo codecSpecificInfo) {
                VideoEncoderWrapper.nativeOnEncodedFrame(j16, encodedImage);
            }
        };
    }

    public static Integer getScalingSettingsHigh(VideoEncoder.ScalingSettings scalingSettings) {
        return scalingSettings.high;
    }

    public static Integer getScalingSettingsLow(VideoEncoder.ScalingSettings scalingSettings) {
        return scalingSettings.low;
    }

    public static boolean getScalingSettingsOn(VideoEncoder.ScalingSettings scalingSettings) {
        return scalingSettings.f321749on;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnEncodedFrame(long j16, EncodedImage encodedImage);
}
