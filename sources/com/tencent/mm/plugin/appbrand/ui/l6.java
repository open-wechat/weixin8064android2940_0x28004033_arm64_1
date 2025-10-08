package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppBrandPreLoadingUI f84615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(AppBrandPreLoadingUI appBrandPreLoadingUI) {
        super(0);
        this.f84615d = appBrandPreLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        l91.j jVar;
        AppBrandInitConfigWC appBrandInitConfigWC;
        ki5.v[] vVarArr = AppBrandPreLoadingUI.B;
        AppBrandPreLoadingUI appBrandPreLoadingUI = this.f84615d;
        if (appBrandPreLoadingUI.V6() != 4) {
            return new b9(appBrandPreLoadingUI);
        }
        l91.h hVar = l91.h.f296797a;
        int i16 = appBrandPreLoadingUI.f84161o;
        synchronized (hVar) {
            jVar = (l91.j) l91.h.f296798b.get(i16);
        }
        if (jVar == null || (appBrandInitConfigWC = jVar.f296804c) == null) {
            return new ka(appBrandPreLoadingUI);
        }
        sc scVarC = r5.c(appBrandPreLoadingUI, appBrandInitConfigWC);
        return scVarC == null ? new e6(appBrandPreLoadingUI, appBrandInitConfigWC, appBrandPreLoadingUI.f84170x) : scVarC;
    }
}
