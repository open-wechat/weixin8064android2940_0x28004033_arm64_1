package p41;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f324161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324162e;

    public l(AppBrandCameraView appBrandCameraView, e4 e4Var) {
        this.f324162e = appBrandCameraView;
        this.f324161d = e4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e4 e4Var = this.f324161d;
        String string = e4Var.toString();
        AppBrandCameraView appBrandCameraView = this.f324162e;
        m2.j("MicroMsg.AppBrandCameraView", "currentOrientationRecord %s, lateOrientationState: %s", string, appBrandCameraView.U.toString());
        long j16 = appBrandCameraView.S;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 >= 750 && appBrandCameraView.V.get() && e4Var == appBrandCameraView.U) {
            m2.j("MicroMsg.AppBrandCameraView", "reopen camera", null);
            MMSightRecordView mMSightRecordView = appBrandCameraView.F;
            appBrandCameraView.i();
            appBrandCameraView.h();
            x xVar = appBrandCameraView.P;
            if (xVar != null) {
                MMSightRecordView mMSightRecordView2 = appBrandCameraView.F;
                m2.j("MicroMsg.FrameDataCallbackHelper", "rebindRecordView, bufferId: %d", Integer.valueOf(xVar.f324204d));
                if (!xVar.f324203c) {
                    m2.j("MicroMsg.FrameDataCallbackHelper", "needn't callback", null);
                } else if (xVar.f324204d == Integer.MIN_VALUE) {
                    m2.j("MicroMsg.FrameDataCallbackHelper", "buffer id illegal", null);
                } else {
                    com.tencent.mm.plugin.appbrand.jsruntime.h0 h0Var = xVar.f324202b;
                    if (h0Var == null) {
                        m2.s("MicroMsg.FrameDataCallbackHelper", "rebindRecordView mSharedBufferAddon null", null);
                    } else {
                        if (mMSightRecordView != null) {
                            mMSightRecordView.c(null, null);
                        }
                        if (mMSightRecordView2 != null) {
                            ByteBuffer byteBufferW0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0Var).w0(xVar.f324204d);
                            if (byteBufferW0 != null) {
                                mMSightRecordView2.c(byteBufferW0, xVar);
                            } else {
                                m2.s("MicroMsg.FrameDataCallbackHelper", "buffer is null", null);
                            }
                        }
                    }
                }
            }
        }
        appBrandCameraView.T = false;
    }
}
