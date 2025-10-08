package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandOptionsPickerV3;
import java.util.Arrays;

/* loaded from: classes14.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String[] f77842d;

    /* renamed from: e */
    public final /* synthetic */ int f77843e;

    /* renamed from: f */
    public final /* synthetic */ h0 f77844f;

    public e0(h0 h0Var, String[] strArr, int i16) {
        this.f77844f = h0Var;
        this.f77842d = strArr;
        this.f77843e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        h0 h0Var = this.f77844f;
        AppBrandOptionsPickerV3 appBrandOptionsPickerV3 = (AppBrandOptionsPickerV3) h0Var.c(AppBrandOptionsPickerV3.class);
        if (appBrandOptionsPickerV3 == null) {
            h0Var.d("fail cant init view", null);
            return;
        }
        ke1.b bVar = h0Var.f288792d;
        bVar.post(new f0(h0Var, bVar));
        appBrandOptionsPickerV3.f86553h = this.f77843e;
        appBrandOptionsPickerV3.b();
        String[] strArr = this.f77842d;
        appBrandOptionsPickerV3.f86549d = strArr;
        appBrandOptionsPickerV3.f86550e.f(Arrays.asList(strArr));
        bVar.setOnResultListener(new g0(h0Var, bVar, appBrandOptionsPickerV3));
        bVar.setHeader(h0Var.f77860h);
        bVar.i();
    }
}
