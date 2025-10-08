package com.tencent.mm.plugin.appbrand;

import android.view.KeyEvent;

/* loaded from: classes8.dex */
public class p4 extends ec {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f81269c;

    public p4(AppBrandRuntimeContainer appBrandRuntimeContainer) {
        this.f81269c = appBrandRuntimeContainer;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent keyEvent) {
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = this.f81269c.f70520x;
        if (g1Var != null) {
            return g1Var.f(keyEvent);
        }
        return false;
    }
}
