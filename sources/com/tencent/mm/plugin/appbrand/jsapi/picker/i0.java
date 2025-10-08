package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandTimePickerV2;

/* loaded from: classes14.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f77853d;

    public i0(k0 k0Var) {
        this.f77853d = k0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        k0 k0Var = this.f77853d;
        AppBrandTimePickerV2 appBrandTimePickerV2 = (AppBrandTimePickerV2) k0Var.c(AppBrandTimePickerV2.class);
        if (appBrandTimePickerV2 == null) {
            k0Var.d("fail cant init view", null);
            return;
        }
        ke1.b bVar = k0Var.f288792d;
        appBrandTimePickerV2.setMinTime(k0Var.f77861m, k0Var.f77862n);
        appBrandTimePickerV2.setMaxTime(k0Var.f77863o, k0Var.f77864p);
        appBrandTimePickerV2.init(k0Var.f77865q, k0Var.f77866r);
        bVar.setOnResultListener(new j0(k0Var));
        bVar.setHeader(k0Var.f77860h);
        bVar.i();
    }
}
