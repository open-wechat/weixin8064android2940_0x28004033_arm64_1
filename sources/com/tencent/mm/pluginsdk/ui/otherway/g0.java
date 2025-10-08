package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes6.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f180506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f180507e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f180508f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ej.m f180509g;

    public g0(k0 k0Var, u uVar, c75.s0 s0Var, ej.m mVar) {
        this.f180506d = k0Var;
        this.f180507e = uVar;
        this.f180508f = s0Var;
        this.f180509g = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f180506d;
        y60.g gVar = k0Var.f180541f;
        if (gVar != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbo_ad_component_uninterested", "view_clk", gVar.f430154e, 35480);
        }
        a aVar = k0Var.f180540e;
        u uVar = this.f180507e;
        if (aVar != null) {
            aVar.a(uVar);
        }
        this.f180508f.f20432f.notifyDataSetChanged();
        d5 d5Var = k0Var.f180542g;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        ej.m mVar = this.f180509g;
        if (mVar != null && (str = mVar.f221725a) != null) {
            ((dj.w) ((ej.i) bv4.n0.c(ej.i.class))).da(str);
            uVar.f180587p = true;
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
