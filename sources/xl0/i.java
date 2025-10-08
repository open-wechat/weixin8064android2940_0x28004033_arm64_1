package xl0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a */
    public final /* synthetic */ int f424614a;

    /* renamed from: b */
    public final /* synthetic */ s f424615b;

    public i(int i16, s sVar) {
        this.f424614a = i16;
        this.f424615b = sVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession session, CaptureRequest request, Surface target, long j16) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(target, "target");
        super.onCaptureBufferLost(session, request, target, j16);
        m2.j("MicroMsg.Camera.Camera2Impl", "onCaptureBufferLost request:" + request, null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.Camera.Camera2Impl", "onCaptureCompleted", null);
        super.onCaptureCompleted(session, request, result);
        m2.j("MicroMsg.Camera.Camera2Impl", "handleAFResult", null);
        Integer num = (Integer) result.get(CaptureResult.CONTROL_AF_STATE);
        if ((num != null && num.intValue() == 4) || (num != null && num.intValue() == 5)) {
            m2.j("MicroMsg.Camera.Camera2Impl", "STATE_TOUCH_FOCUSING and state is  " + result.get(CaptureResult.CONTROL_AF_STATE), null);
            s sVar = this.f424615b;
            CaptureRequest.Builder builder = sVar.f424646v;
            if (builder != null) {
                builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            CaptureRequest.Builder builder2 = sVar.f424646v;
            if (builder2 != null) {
                builder2.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
            }
            sVar.O();
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession session, CaptureRequest request, CaptureFailure failure) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(failure, "failure");
        super.onCaptureFailed(session, request, failure);
        dm0.a.f214982a.b(this.f424614a, false);
        m2.e("MicroMsg.Camera.Camera2Impl", "onCaptureFailed request:" + request, null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession session, CaptureRequest request, CaptureResult partialResult) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(partialResult, "partialResult");
        super.onCaptureProgressed(session, request, partialResult);
        m2.j("MicroMsg.Camera.Camera2Impl", "onCaptureProgressed request:" + request, null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession session, int i16) {
        kotlin.jvm.internal.o.g(session, "session");
        super.onCaptureSequenceAborted(session, i16);
        m2.j("MicroMsg.Camera.Camera2Impl", "onCaptureSequenceAborted", null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession session, int i16, long j16) {
        kotlin.jvm.internal.o.g(session, "session");
        super.onCaptureSequenceCompleted(session, i16, j16);
        m2.j("MicroMsg.Camera.Camera2Impl", "onCaptureSequenceCompleted sequenceId:" + i16, null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession session, CaptureRequest request, long j16, long j17) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(request, "request");
        m2.j("MicroMsg.Camera.Camera2Impl", "onCaptureStarted", null);
        super.onCaptureStarted(session, request, j16, j17);
    }
}
