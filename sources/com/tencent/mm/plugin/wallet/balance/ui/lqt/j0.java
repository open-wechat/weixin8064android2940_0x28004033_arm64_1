package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes6.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168198f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168199g;

    public j0(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168199g = walletLqtDetailUI;
        this.f168196d = jSONObject;
        this.f168197e = qi4Var;
        this.f168198f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22449, 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt plan list", null);
        qi4 qi4Var = this.f168197e;
        ViewGroup viewGroup = this.f168198f;
        WalletLqtDetailUI walletLqtDetailUI = this.f168199g;
        WalletLqtDetailUI.L6(walletLqtDetailUI, this.f168196d, qi4Var, viewGroup);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositPlanListUseCase(walletLqtDetailUI.getContext(), new Bundle());
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
