package com.tencent.mm.plugin.appbrand.ad.ui;

import com.tencent.mm.plugin.appbrand.ad.jsapi.n;
import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import oh5.l;

/* loaded from: classes8.dex */
public class j implements fc {

    /* renamed from: a */
    public final /* synthetic */ AppBrandAdUI f70631a;

    public j(AppBrandAdUI appBrandAdUI) {
        this.f70631a = appBrandAdUI;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(c0 c0Var, l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        n nVar = new n();
        nVar.f70600i = "menu";
        nVar.x((com.tencent.mm.plugin.appbrand.service.c0) this.f70631a.f70607f.f70473p, this.f70631a, c0Var);
    }
}
