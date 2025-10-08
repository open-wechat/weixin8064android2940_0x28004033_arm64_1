package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements com.tencent.mm.plugin.appbrand.backgroundrunning.u0 {

    /* renamed from: a */
    public final /* synthetic */ d f73635a;

    public a(d dVar) {
        this.f73635a = dVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.u0
    public void a(AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel) {
        if (appBrandBackgroundRunningOperationParcel != null && this.f73635a.f73651w.f70470m.equals(appBrandBackgroundRunningOperationParcel.f72515d) && this.f73635a.f73651w.f70472o.f72851g == appBrandBackgroundRunningOperationParcel.f72516e && appBrandBackgroundRunningOperationParcel.f72517f == 8) {
            int i16 = appBrandBackgroundRunningOperationParcel.f72518g;
            if (i16 != 1) {
                if (i16 == 2 || i16 == 3) {
                    d dVar = this.f73635a;
                    zh1.x xVar = dVar.f87724h;
                    BallInfo ballInfoP0 = xVar != null ? xVar.p0(dVar.f87720d) : null;
                    if (ballInfoP0 != null) {
                        if (!ballInfoP0.I) {
                            m2.s(dVar.f73650v, "removeBackgroundPlayAudioBall, passive is false", null);
                            return;
                        }
                        m2.j(dVar.f73650v, "removeBackgroundPlayAudioBall, remove passive float ball", null);
                        dVar.a0();
                        dVar.f73653y = false;
                        return;
                    }
                    m2.j(dVar.f73650v, "removeBackgroundPlayAudioBall, no this float ball", null);
                    wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
                    int i17 = dVar.f87720d.H;
                    ((vt.p0) k0Var).getClass();
                    Boolean bool = ji1.w.f280213a;
                    dVar.d2(i17 & (-129));
                    return;
                }
                return;
            }
            d dVar2 = this.f73635a;
            if (dVar2.B1()) {
                m2.j(dVar2.f73650v, "onSendBackgroundRunningOperation, add audio of video background play state to float ball", null);
                wt.k0 k0Var2 = (wt.k0) bv4.n0.c(wt.k0.class);
                int i18 = dVar2.f87720d.H;
                ((vt.p0) k0Var2).getClass();
                Boolean bool2 = ji1.w.f280213a;
                dVar2.d2(i18 | 128);
                dVar2.c2(true);
                return;
            }
            m2.j(dVar2.f73650v, "onSendBackgroundRunningOperation, add passive audio of video background play float ball", null);
            dVar2.b2(dVar2.x2());
            dVar2.c2(true);
            dVar2.Z1(false);
            wt.k0 k0Var3 = (wt.k0) bv4.n0.c(wt.k0.class);
            int i19 = dVar2.f87720d.H;
            ((vt.p0) k0Var3).getClass();
            Boolean bool3 = ji1.w.f280213a;
            dVar2.d2(i19 | 128);
            dVar2.A1().f87673f = 13;
            dVar2.G0();
            dVar2.c1();
            dVar2.f73653y = true;
        }
    }
}
