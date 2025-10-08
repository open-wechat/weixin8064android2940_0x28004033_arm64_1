package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandOptionsPickerV3;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class g0 implements ke1.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ke1.b f77849a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandOptionsPickerV3 f77850b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f77851c;

    public g0(h0 h0Var, ke1.b bVar, AppBrandOptionsPickerV3 appBrandOptionsPickerV3) {
        this.f77851c = h0Var;
        this.f77849a = bVar;
        this.f77850b = appBrandOptionsPickerV3;
    }

    @Override // ke1.t
    public void a(boolean z16, Object obj) throws Resources.NotFoundException {
        this.f77849a.d(true);
        h0 h0Var = this.f77851c;
        if (!z16) {
            h0Var.d("fail cancel", null);
            return;
        }
        HashMap map = new HashMap(2);
        AppBrandOptionsPickerV3 appBrandOptionsPickerV3 = this.f77850b;
        appBrandOptionsPickerV3.f86550e.e();
        map.put("value", appBrandOptionsPickerV3.f86549d[appBrandOptionsPickerV3.f86552g]);
        appBrandOptionsPickerV3.f86550e.e();
        map.put(oa.b.INDEX, Integer.valueOf(appBrandOptionsPickerV3.f86552g));
        h0Var.d("ok", map);
    }
}
