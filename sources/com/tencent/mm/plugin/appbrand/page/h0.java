package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f81592d;

    /* renamed from: e */
    public final /* synthetic */ String f81593e;

    /* renamed from: f */
    public final /* synthetic */ String f81594f;

    /* renamed from: g */
    public final /* synthetic */ String f81595g;

    /* renamed from: h */
    public final /* synthetic */ AppBrandMenuHeader f81596h;

    public h0(AppBrandMenuHeader appBrandMenuHeader, String str, String str2, String str3, String str4) {
        this.f81596h = appBrandMenuHeader;
        this.f81592d = str;
        this.f81593e = str2;
        this.f81594f = str3;
        this.f81595g = str4;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        this.f81596h.b(this.f81592d, this.f81593e, this.f81594f);
        com.tencent.mm.plugin.appbrand.report.s0.k(this.f81595g, 2, 2, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
