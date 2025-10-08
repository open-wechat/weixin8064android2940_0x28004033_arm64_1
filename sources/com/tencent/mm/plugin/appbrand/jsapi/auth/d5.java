package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class d5 implements o0.a {

    /* renamed from: a */
    public final /* synthetic */ AppBrandRuntime f74974a;

    public d5(AppBrandRuntime appBrandRuntime) {
        this.f74974a = appBrandRuntime;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        wd1.g1 g1Var = new wd1.g1(this.f74974a.f70463d);
        g1Var.setMessage(com.tencent.mm.sdk.platformtools.a3.j(R.string.vx));
        return g1Var;
    }
}
