package xl0;

import android.hardware.camera2.CameraCaptureSession;
import com.tencent.mm.sdk.platformtools.m2;
import ql0.y;

/* loaded from: classes13.dex */
public final class p extends CameraCaptureSession.StateCallback {

    /* renamed from: a */
    public final /* synthetic */ s f424635a;

    public p(s sVar) {
        this.f424635a = sVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession session) {
        kotlin.jvm.internal.o.g(session, "session");
        super.onClosed(session);
        m2.j("MicroMsg.Camera.Camera2Impl", "sessionCallback onClosed", null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigureFailed(CameraCaptureSession session) {
        kotlin.jvm.internal.o.g(session, "session");
        m2.e("MicroMsg.Camera.Camera2Impl", "sessionCallback onConfigureFailed", null);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession session) {
        kotlin.jvm.internal.o.g(session, "session");
        m2.j("MicroMsg.Camera.Camera2Impl", "sessionCallback onConfigured", null);
        s sVar = this.f424635a;
        y yVar = sVar.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).m("afterSessionFinishToPreview", new o(sVar, session, null));
        }
    }
}
