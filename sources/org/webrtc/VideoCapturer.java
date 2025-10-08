package org.webrtc;

import android.content.Context;

/* loaded from: classes13.dex */
public interface VideoCapturer {
    void changeCaptureFormat(int i16, int i17, int i18);

    void dispose();

    void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver);

    boolean isScreencast();

    void startCapture(int i16, int i17, int i18);

    void stopCapture();
}
