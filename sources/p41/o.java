package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o implements t63.j {

    /* renamed from: a */
    public final /* synthetic */ s f324169a;

    public o(s sVar) {
        this.f324169a = sVar;
    }

    @Override // t63.j
    public void a(boolean z16) {
        m2.j("MicroMsg.AppBrandCameraView", "onRecordFinish error %b", Boolean.valueOf(z16));
        AppBrandCameraView appBrandCameraView = this.f324169a.f324187a;
        MMSightRecordView mMSightRecordView = appBrandCameraView.F;
        if (mMSightRecordView == null) {
            m2.j("MicroMsg.AppBrandCameraView", "onRecordFinish recordView is null", null);
            this.f324169a.i(-1, "camera is null", null, null);
            return;
        }
        appBrandCameraView.f75649J = 1;
        String videoFilePath = mMSightRecordView.getVideoFilePath();
        if (z16) {
            this.f324169a.i(-1, "stop error", null, null);
        } else {
            s sVar = this.f324169a;
            if (sVar.f324187a.f75662r) {
                sVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new q(sVar, videoFilePath));
            } else {
                s.e(sVar, videoFilePath);
            }
        }
        s sVar2 = this.f324169a;
        sVar2.getClass();
        int i16 = AppBrandCameraView.f75648x0;
        AppBrandCameraView appBrandCameraView2 = sVar2.f324187a;
        appBrandCameraView2.o();
        appBrandCameraView2.f75664t = false;
    }
}
