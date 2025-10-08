package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class e8 implements r93.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandUI f84455a;

    public e8(AppBrandUI appBrandUI) {
        this.f84455a = appBrandUI;
    }

    @Override // r93.b
    public Object a() {
        fa1.c cVarO2;
        AppBrandRuntime activeRuntime = this.f84455a.h7().getActiveRuntime();
        if (!(activeRuntime instanceof com.tencent.mm.plugin.appbrand.k6) || (cVarO2 = ((com.tencent.mm.plugin.appbrand.k6) activeRuntime).o2()) == null) {
            return null;
        }
        return cVarO2.f13397a;
    }

    @Override // r93.b
    public boolean b() {
        if (this.f84455a.h7().getActiveRuntime() instanceof com.tencent.mm.plugin.appbrand.k6) {
            return !((com.tencent.mm.plugin.appbrand.k6) r0).L1();
        }
        return true;
    }
}
