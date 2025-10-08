package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class s3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f83355a;

    public s3(h3 h3Var) {
        this.f83355a = h3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean z16;
        boolean z17 = t9.f83776a;
        synchronized (t9.class) {
            z16 = t9.f83777b;
        }
        this.f83355a.h("ensureXWebPreLoaded xwebLoaded %b", Boolean.valueOf(z16));
        if (z16) {
            return Boolean.TRUE;
        }
        e65.b bVarC = e65.u.c();
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f83355a.f73817b.f70470m, KSProcessWeAppLaunch.stepPrepareWebView);
        this.f83355a.f73817b.f1(new q3(this, bVarC, System.currentTimeMillis()));
        this.f83355a.f73817b.g1(new r3(this));
        return Boolean.FALSE;
    }
}
