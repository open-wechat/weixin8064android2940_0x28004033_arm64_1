package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes6.dex */
public class f6 extends com.tencent.mm.plugin.appbrand.kc {

    /* renamed from: a */
    public final /* synthetic */ AppBrandPluginUI f84474a;

    public f6(AppBrandPluginUI appBrandPluginUI) {
        this.f84474a = appBrandPluginUI;
    }

    @Override // com.tencent.mm.plugin.appbrand.jc
    public void d(int i16, float f16) {
        if (1 == i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "load convertActivityToTranslucent", null);
            tw4.f.c(this.f84474a, null);
        }
    }
}
