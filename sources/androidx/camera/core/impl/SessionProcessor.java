package androidx.camera.core.impl;

import androidx.camera.core.CameraInfo;

/* loaded from: classes14.dex */
public interface SessionProcessor {

    public interface CaptureCallback {
        void onCaptureFailed(int i16);

        void onCaptureProcessStarted(int i16);

        void onCaptureSequenceAborted(int i16);

        void onCaptureSequenceCompleted(int i16);

        void onCaptureStarted(int i16, long j16);
    }

    void abortCapture(int i16);

    void deInitSession();

    SessionConfig initSession(CameraInfo cameraInfo, OutputSurface outputSurface, OutputSurface outputSurface2, OutputSurface outputSurface3);

    void onCaptureSessionEnd();

    void onCaptureSessionStart(RequestProcessor requestProcessor);

    void setParameters(Config config);

    int startCapture(CaptureCallback captureCallback);

    int startRepeating(CaptureCallback captureCallback);

    void stopRepeating();
}
