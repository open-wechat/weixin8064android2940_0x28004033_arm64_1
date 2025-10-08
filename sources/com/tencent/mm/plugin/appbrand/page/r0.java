package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;
import wq4.t15;

/* loaded from: classes6.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t15 f81957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f81958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandMenuHeader f81960g;

    public r0(AppBrandMenuHeader appBrandMenuHeader, t15 t15Var, com.tencent.mm.plugin.appbrand.k6 k6Var, String str) {
        this.f81960g = appBrandMenuHeader;
        this.f81957d = t15Var;
        this.f81958e = k6Var;
        this.f81959f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        t15 t15Var = this.f81957d;
        w0Var.f275952b = t15Var.f410397i;
        w0Var.f275960f = t15Var.f410398m;
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.m1.CTRL_INDEX;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f81960g.getContext(), w0Var);
        com.tencent.mm.plugin.appbrand.report.s0.f(this.f81958e.f70470m, this.f81958e.g2().e1(), this.f81959f, 4, this.f81960g.f81295f ? 2 : 1);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
