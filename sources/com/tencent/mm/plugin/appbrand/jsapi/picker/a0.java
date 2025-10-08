package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandMultiOptionsPickerV2;

/* loaded from: classes14.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ke1.j f77826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f77827f;

    public a0(b0 b0Var, int i16, ke1.j jVar) {
        this.f77827f = b0Var;
        this.f77825d = i16;
        this.f77826e = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f77827f;
        ke1.b bVarB = b0Var.b(false);
        AppBrandMultiOptionsPickerV2 appBrandMultiOptionsPickerV2 = (AppBrandMultiOptionsPickerV2) ((bVarB == null || !AppBrandMultiOptionsPickerV2.class.isInstance(bVarB.getPicker())) ? null : bVarB.getPicker());
        if (appBrandMultiOptionsPickerV2 == null) {
            b0Var.d("fail picker not exists", null);
        } else {
            appBrandMultiOptionsPickerV2.d(this.f77825d, this.f77826e);
            b0Var.d("ok", null);
        }
    }
}
