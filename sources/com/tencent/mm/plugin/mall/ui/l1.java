package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m1 f139662d;

    public l1(m1 m1Var) {
        this.f139662d = m1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/MallIndexUI$WalletView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallIndexUI.c7(this.f139662d.f139669h);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(15);
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/MallIndexUI$WalletView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
