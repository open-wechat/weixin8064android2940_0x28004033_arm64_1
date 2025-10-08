package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class e1 extends q8 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r1 f79693g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(r1 r1Var, AppBrandRuntime appBrandRuntime, n1 n1Var) {
        super(appBrandRuntime, n1Var);
        this.f79693g = r1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.q8, c65.a
    public void dead() {
        StringBuilder sb6 = new StringBuilder("dead() hash=");
        sb6.append(hashCode());
        sb6.append(", appId:");
        AppBrandRuntime appBrandRuntime = this.f80208d;
        sb6.append(appBrandRuntime != null ? appBrandRuntime.f70470m : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchPrepareCallbackWrapper", sb6.toString(), null);
        AppBrandRuntime appBrandRuntime2 = this.f80208d;
        if (appBrandRuntime2 != null) {
            appBrandRuntime2.Z3(this);
        }
        this.f80208d = null;
        this.f80209e = null;
        this.f80210f = true;
        if (this.f79693g.f80221d != null) {
            com.tencent.mm.ipcinvoker.extension.l.c(this.f79693g.f80221d);
            this.f79693g.f80221d = null;
        }
    }
}
