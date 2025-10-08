package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f139639d;

    public j1(k1 k1Var) {
        this.f139639d = k1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/MallIndexUI$PosView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(5);
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 1);
        k1 k1Var = this.f139639d;
        oq4.l.j(k1Var.f139651h.getContext(), "offline", ".ui.WalletOfflineEntranceUI", intent, null);
        com.tencent.mm.wallet_core.model.n1.d(9, 0);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11850, 5, 0);
        g0Var.c(14419, k1Var.f139651h.f139473i, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/MallIndexUI$PosView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
