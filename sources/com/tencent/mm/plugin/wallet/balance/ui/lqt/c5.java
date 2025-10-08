package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.kw4;

/* loaded from: classes10.dex */
public class c5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw4 f168100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f168101e;

    public c5(d5 d5Var, kw4 kw4Var) {
        this.f168101e = d5Var;
        this.f168100d = kw4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtPlanHomeUI walletLqtPlanHomeUI = this.f168101e.f168130k;
        int i16 = WalletLqtPlanHomeUI.f167999t;
        walletLqtPlanHomeUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "go to Plan DetailUI", null);
        Intent intent = new Intent(walletLqtPlanHomeUI, (Class<?>) WalletLqtPlanDetailUI.class);
        intent.putExtra("key_plan_item_detail", com.tencent.mm.plugin.wallet.balance.model.lqt.u.q(this.f168100d));
        walletLqtPlanHomeUI.startActivityForResult(intent, 5);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
