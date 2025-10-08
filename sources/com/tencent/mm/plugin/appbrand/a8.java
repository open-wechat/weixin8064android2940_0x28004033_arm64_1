package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class a8 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f70568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b8 f70569e;

    public a8(b8 b8Var, e3 e3Var) {
        this.f70569e = b8Var;
        this.f70568d = e3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ICommLibReader iCommLibReader = (ICommLibReader) obj;
        if (!this.f70569e.f72357c.q0()) {
            this.f70569e.f72357c.K2();
            String str = this.f70569e.f72357c.f70470m;
            String strZ0 = iCommLibReader.Z0();
            com.tencent.mm.plugin.appbrand.report.quality.r0 r0Var = (com.tencent.mm.plugin.appbrand.report.quality.r0) ((HashMap) com.tencent.mm.plugin.appbrand.report.quality.r0.f83218m).get(str);
            if (r0Var != null) {
                r0Var.f83228i = strZ0;
            }
            this.f70568d.d();
            com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f70569e.f72357c.f70470m, KSProcessWeAppLaunch.stepWaitForCommLibConfirm);
        }
        return oh5.f0.f319900a;
    }
}
