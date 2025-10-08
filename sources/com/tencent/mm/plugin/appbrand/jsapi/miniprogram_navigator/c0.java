package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;

/* loaded from: classes8.dex */
public class c0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f77344a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77345b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f77346c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchParcel f77347d;

    public c0(i0 i0Var, zc1.e0 e0Var, com.tencent.mm.plugin.appbrand.y yVar, g gVar, LaunchParcel launchParcel) {
        this.f77344a = e0Var;
        this.f77345b = yVar;
        this.f77346c = gVar;
        this.f77347d = launchParcel;
    }

    @Override // a65.a
    public Object call(Object obj) {
        AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) obj;
        if (this.f77344a.f443487a != null) {
            ((da1.k) this.f77344a.f443487a).dismiss();
        }
        if (appBrandInitConfigLU == null) {
            e65.u.b().a(new Exception("get attrs failed"));
            return null;
        }
        if (TextUtils.isEmpty(appBrandInitConfigLU.f72848d)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            e65.u.b().a(new Exception("get invalid appId"));
            return null;
        }
        if (!this.f77345b.isRunning()) {
            e65.u.b().a(new Exception("fail:interrupted"));
            return null;
        }
        ge.n nVar = (ge.n) this.f77345b.getRuntime();
        if (nVar == null) {
            e65.u.b().a(new Exception("fail:internal error"));
            return null;
        }
        g gVar = this.f77346c;
        if (gVar != null) {
            gVar.b(appBrandInitConfigLU);
        }
        appBrandInitConfigLU.X = nVar.a0().X;
        nVar.P1(appBrandInitConfigLU, this.f77347d.f80024o);
        g gVar2 = this.f77346c;
        if (gVar2 == null) {
            return null;
        }
        gVar2.a(true, "ok");
        return null;
    }
}
