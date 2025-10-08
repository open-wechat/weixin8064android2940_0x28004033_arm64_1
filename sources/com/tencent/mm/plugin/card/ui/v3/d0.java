package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.er;

/* loaded from: classes4.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f89923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f89925f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f89926g;

    public d0(g0 g0Var, c75.s0 s0Var, w wVar, int i16) {
        this.f89923d = g0Var;
        this.f89924e = s0Var;
        this.f89925f = wVar;
        this.f89926g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$showCollapseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f89923d;
        g0Var.getClass();
        w wVar = this.f89925f;
        er erVarA = wVar.a();
        c75.s0 s0Var = this.f89924e;
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.bvd);
        if (viewGroup.getChildCount() > erVarA.f398430w) {
            String str = g0Var.f89941e.f89874m;
            viewGroup.getChildCount();
            int childCount = viewGroup.getChildCount() - 1;
            int i16 = erVarA.f398430w;
            if (i16 <= childCount) {
                while (true) {
                    viewGroup.removeViewAt(childCount);
                    if (childCount == i16) {
                        break;
                    } else {
                        childCount--;
                    }
                }
            }
        }
        wVar.a();
        g0Var.q(s0Var, wVar, this.f89926g);
        wVar.f90011e = false;
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$showCollapseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
