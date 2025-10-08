package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes6.dex */
public class q2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168318g;

    public q2(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168318g = walletLqtDetailUI;
        this.f168315d = jSONObject;
        this.f168316e = qi4Var;
        this.f168317f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt make plan", null);
        qi4 qi4Var = this.f168316e;
        ViewGroup viewGroup = this.f168317f;
        WalletLqtDetailUI walletLqtDetailUI = this.f168318g;
        WalletLqtDetailUI.L6(walletLqtDetailUI, this.f168315d, qi4Var, viewGroup);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22449, 2);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositMakePlanUseCase(walletLqtDetailUI.getContext(), new Bundle());
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
