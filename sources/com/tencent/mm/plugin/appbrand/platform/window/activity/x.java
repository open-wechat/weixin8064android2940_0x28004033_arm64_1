package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.report.model.WeAppQualityRequestOrientationStruct;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f82581d;

    public x(y yVar) {
        this.f82581d = yVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.s("MicroMsg.AppBrandDeviceOrientationRetrier", "hy: still not cancelled, trigger retry", null);
        b0 b0Var = this.f82581d.f82583e;
        int i16 = b0Var.f82477a + 1;
        b0Var.f82477a = i16;
        if (i16 <= 3) {
            a0 a0Var = b0Var.f82478b;
            if (a0Var != null) {
                t tVar = (t) a0Var;
                Activity activity = tVar.f82563b;
                if (!activity.isDestroyed()) {
                    nb1.m mVar = tVar.f82562a.f82569a;
                    tVar.f82564c.getClass();
                    activity.setRequestedOrientation(mVar.f309630d);
                }
            }
            return true;
        }
        a0 a0Var2 = b0Var.f82478b;
        if (a0Var2 != null) {
            t tVar2 = (t) a0Var2;
            v vVar = tVar2.f82562a;
            m2.e("MicroMsg.AppBrandDeviceOrientationHandler", "hy: activity not turn to correct orientation for long time, request[%s]", vVar);
            nb1.l lVar = vVar.f82570b;
            nb1.m mVar2 = vVar.f82569a;
            if (lVar != null) {
                lVar.a(mVar2, false);
            }
            w wVar = tVar2.f82564c;
            if (wVar.f82572a == null) {
                k0 k0Var = (k0) bv4.n0.c(k0.class);
                wVar.f82572a = k0Var;
                if (k0Var != null) {
                    nb1.m mVarA = wVar.a();
                    WeAppQualityRequestOrientationStruct weAppQualityRequestOrientationStruct = new WeAppQualityRequestOrientationStruct();
                    weAppQualityRequestOrientationStruct.f82831d = mVar2.f309630d;
                    weAppQualityRequestOrientationStruct.f82832e = mVarA.f309630d;
                    weAppQualityRequestOrientationStruct.k();
                }
            }
        }
        return false;
    }
}
