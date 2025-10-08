package com.tencent.mm.plugin.appbrand.page;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;

/* loaded from: classes8.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigLU f81543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f81544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandSysConfigLU f81545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n1 f81546g;

    public g1(n1 n1Var, AppBrandInitConfigLU appBrandInitConfigLU, com.tencent.luggage.sdk.jsapi.component.b bVar, AppBrandSysConfigLU appBrandSysConfigLU) {
        this.f81546g = n1Var;
        this.f81543d = appBrandInitConfigLU;
        this.f81544e = bVar;
        this.f81545f = appBrandSysConfigLU;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = ((ge.n) this.f81546g.f81801a).H1() != null ? this.f81543d.f28806v : "";
        new j31.d().x(((h7) this.f81544e).c1(), j31.c.BeforeJumpToProfile, 0);
        com.tencent.luggage.sdk.jsapi.component.b bVar = this.f81544e;
        MMToClientEvent.x(bVar.getAppId(), new h61.c(bVar));
        h21.f5 f5Var = new h21.f5();
        f5Var.f258179a = this.f81545f.f258267e;
        f5Var.f258188j = 3;
        com.tencent.luggage.sdk.jsapi.component.b bVar2 = this.f81544e;
        f5Var.f258189k = bVar2.L != null ? bVar2.e1() : "";
        f5Var.f258186h = this.f81545f.f258277r.f71036d;
        f5Var.f258185g = this.f81545f.f258277r.pkgVersion;
        AppBrandProfileUI.L6(this.f81544e.getF139119d(), this.f81543d.f28810x, 3, 1236, str, true, f5Var.a(), null, ActivityStarterIpcDelegate.a(this.f81544e.getF139119d()), -1);
        com.tencent.mm.plugin.appbrand.report.s0.e(this.f81544e.getAppId(), this.f81544e.e1(), 6, "", com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
    }
}
