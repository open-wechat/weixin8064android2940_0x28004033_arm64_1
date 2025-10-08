package com.tencent.mm.plugin.appbrand.profile;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;

/* loaded from: classes8.dex */
public final class l implements com.tencent.mm.plugin.appbrand.jsruntime.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f82596d;

    public l(o oVar) {
        this.f82596d = oVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
    public final void onDestroy() {
        o oVar = this.f82596d;
        if (oVar.f82606n) {
            AppBrandCommonBindingJni appBrandCommonBindingJni = oVar.f82601f;
            if (appBrandCommonBindingJni != null) {
                appBrandCommonBindingJni.stopInspector(0);
            }
            oVar.f82606n = false;
        }
    }
}
