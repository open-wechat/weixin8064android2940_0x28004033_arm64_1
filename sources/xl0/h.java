package xl0;

import android.hardware.camera2.CameraDevice;
import com.tencent.mm.sdk.platformtools.m2;
import ql0.y;

/* loaded from: classes13.dex */
public final class h extends ym0.k {

    /* renamed from: a */
    public final /* synthetic */ s f424612a;

    /* renamed from: b */
    public final /* synthetic */ int f424613b;

    public h(s sVar, int i16) {
        this.f424612a = sVar;
        this.f424613b = i16;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onDisconnected(CameraDevice camera) {
        kotlin.jvm.internal.o.g(camera, "camera");
        m2.e("MicroMsg.Camera.Camera2Impl", "sessionCallback onDisconnected " + camera.hashCode(), null);
        s sVar = this.f424612a;
        y yVar = sVar.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).m("Camera2Close", new e(camera, sVar, null));
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onError(CameraDevice camera, int i16) {
        kotlin.jvm.internal.o.g(camera, "camera");
        m2.e("MicroMsg.Camera.Camera2Impl", "sessionCallback onError:" + i16, null);
        dm0.a.f214982a.b(this.f424613b, false);
        s sVar = this.f424612a;
        y yVar = sVar.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).m("Camera2Close", new f(camera, sVar, null));
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onOpened(CameraDevice camera) {
        s sVar;
        y yVar;
        kotlin.jvm.internal.o.g(camera, "camera");
        m2.j("MicroMsg.Camera.Camera2Impl", "sessionCallback onOpened " + camera.hashCode(), null);
        if (this.f424612a.f384197n.f4299b.f4314a.f4312a > 0 && (yVar = (sVar = this.f424612a).f384193g) != null) {
            ((sl0.m) yVar).m("createCaptureSession", new g(camera, sVar, null));
        }
    }
}
