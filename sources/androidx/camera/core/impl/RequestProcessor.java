package androidx.camera.core.impl;

import java.util.List;

/* loaded from: classes14.dex */
public interface RequestProcessor {

    public interface Callback {
        void onCaptureBufferLost(Request request, long j16, int i16);

        void onCaptureCompleted(Request request, CameraCaptureResult cameraCaptureResult);

        void onCaptureFailed(Request request, CameraCaptureFailure cameraCaptureFailure);

        void onCaptureProgressed(Request request, CameraCaptureResult cameraCaptureResult);

        void onCaptureSequenceAborted(int i16);

        void onCaptureSequenceCompleted(int i16, long j16);

        void onCaptureStarted(Request request, long j16, long j17);
    }

    public interface Request {
        Config getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    void abortCaptures();

    int setRepeating(Request request, Callback callback);

    void stopRepeating();

    int submit(Request request, Callback callback);

    int submit(List<Request> list, Callback callback);
}
