package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class o9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v9 f138629d;

    public o9(v9 v9Var) {
        this.f138629d = v9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUIFunctionUIC$doRedpacketPersonEntranceStyle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doRedpacketPersonEntranceStyle] click entrance", null);
        v9 v9Var = this.f138629d;
        AppCompatActivity activity = v9Var.getActivity();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = activity instanceof LuckyMoneyNewDetailUI ? (LuckyMoneyNewDetailUI) activity : null;
        i13.h.a(64, luckyMoneyNewDetailUI != null ? luckyMoneyNewDetailUI.P2 : null);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = "wxb8f2d39684e3fe62";
        w0Var.f275960f = "pages/customEdit/index.html?channel=202597";
        w0Var.f275954c = 0;
        w0Var.f275967k = 1100;
        w0Var.L = true;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(v9Var.getContext(), w0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUIFunctionUIC$doRedpacketPersonEntranceStyle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
