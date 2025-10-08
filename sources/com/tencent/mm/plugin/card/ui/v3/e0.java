package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.er;

/* loaded from: classes4.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f89929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f89930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89931f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f89932g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f89933h;

    public e0(CouponCardListUI couponCardListUI, g0 g0Var, c75.s0 s0Var, w wVar, int i16) {
        this.f89929d = couponCardListUI;
        this.f89930e = g0Var;
        this.f89931f = s0Var;
        this.f89932g = wVar;
        this.f89933h = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$showExpandLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f89929d.f89874m;
        int i16 = this.f89933h;
        g0 g0Var = this.f89930e;
        g0Var.getClass();
        w wVar = this.f89932g;
        er erVarA = wVar.a();
        c75.s0 s0Var = this.f89931f;
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.bvg);
        if (((ViewGroup) s0Var.n(R.id.bvd)).getChildCount() < erVarA.f398429v) {
            g0Var.o(erVarA.f398430w, -1, s0Var, wVar, i16);
            if (erVarA.f398430w >= erVarA.f398429v) {
                viewGroup.setVisibility(8);
            } else if (x8.K0(wVar.a().f398424q)) {
                g0Var.p(s0Var, wVar, i16);
            } else {
                g0Var.r(s0Var, wVar, i16);
            }
        }
        wVar.f90011e = true;
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$showExpandLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
