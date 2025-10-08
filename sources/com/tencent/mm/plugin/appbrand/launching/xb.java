package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.Objects;

/* loaded from: classes8.dex */
public class xb implements h21.m4 {

    /* renamed from: a */
    public final /* synthetic */ rb f80515a;

    public xb(rb rbVar, ub ubVar) {
        this.f80515a = rbVar;
    }

    @Override // h21.m4
    public void a() {
        AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer;
        rb rbVar = this.f80515a;
        h21.m4 m4Var = rbVar.G;
        if (m4Var != null) {
            m4Var.a();
        }
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(rbVar.f80254q)) {
            com.tencent.mm.plugin.appbrand.appcache.j5.b();
            com.tencent.mm.sdk.platformtools.m2.j(rbVar.f80248h, "beforeSync: sync contact[username(%s) appId(%s)], process preload cgi, is open = [%b]", rbVar.f80249i, rbVar.f80250m, Boolean.TRUE);
            he.d dVar = he.d.f260741a;
            i91.c cVar = new i91.c();
            String id6 = rbVar.D;
            kotlin.jvm.internal.o.g(id6, "id");
            if (((he.c) he.d.f260742b.put(id6, cVar)) != null) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandParallelTasksManager", "add duplicate collection id = [%s]", id6);
            }
            he.c cVarB = dVar.b(rbVar.D, true);
            Objects.requireNonNull(cVarB);
            String str = rbVar.f80249i;
            int i16 = rbVar.f80254q;
            int i17 = rbVar.f80256s;
            cVarB.a(new i91.h(str, i16, i17, rbVar.f80257t, rbVar.f80258u, rbVar.f80259v, rbVar.f80250m, (i17 != 1162 || (appBrandLaunchFromNotifyReferrer = rbVar.H) == null) ? null : appBrandLaunchFromNotifyReferrer.f72889g, rbVar.I, rbVar.f80260w, rbVar.D, rbVar.f80247J));
            cVarB.a(new i91.g(rbVar.f80257t, rbVar.f80249i, rbVar.f80250m, rbVar.D));
            i91.b.a(0);
            com.tencent.mm.plugin.appbrand.keylogger.w.g(rbVar.f80250m, KSProcessWeAppLaunch.stepGetContact_CGI);
        }
    }
}
