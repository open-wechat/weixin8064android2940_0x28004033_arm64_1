package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324157d;

    public j(AppBrandCameraView appBrandCameraView) {
        this.f324157d = appBrandCameraView;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        AppBrandCameraView appBrandCameraView = this.f324157d;
        int i17 = appBrandCameraView.F.getDrawSizePoint().x;
        int i18 = appBrandCameraView.F.getDrawSizePoint().y;
        x xVar = appBrandCameraView.P;
        MMSightRecordView mMSightRecordView = appBrandCameraView.F;
        if (mMSightRecordView == null) {
            xVar.getClass();
            m2.s("MicroMsg.FrameDataCallbackHelper", "listenFrameChange recordView null", null);
            i16 = -1;
        } else {
            com.tencent.mm.plugin.appbrand.jsruntime.h0 h0Var = xVar.f324202b;
            if (h0Var == null) {
                i16 = -2;
            } else {
                int i19 = xVar.f324204d;
                if (i19 != Integer.MIN_VALUE) {
                    m2.j("MicroMsg.FrameDataCallbackHelper", "listenFrameChange destroy last one bufferId:%d", Integer.valueOf(i19));
                    ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0Var).Z(xVar.f324204d);
                }
                com.tencent.mm.plugin.appbrand.jsruntime.n nVar = (com.tencent.mm.plugin.appbrand.jsruntime.n) h0Var;
                int iX = nVar.X(i17 * i18 * 4);
                xVar.f324204d = iX;
                m2.j("MicroMsg.FrameDataCallbackHelper", "listenFrameChange bufferId:%d height:%d width:%d", Integer.valueOf(iX), Integer.valueOf(i18), Integer.valueOf(i17));
                xVar.f324203c = true;
                mMSightRecordView.c(nVar.w0(xVar.f324204d), xVar);
                i16 = xVar.f324204d;
            }
        }
        if (i16 >= 0) {
            ((r0) appBrandCameraView.C).a(null, i16, i17, i18);
            return;
        }
        ((r0) appBrandCameraView.C).a(String.format(Locale.US, "illegal state:%d", Integer.valueOf(i16)), -1, -1, -1);
    }
}
