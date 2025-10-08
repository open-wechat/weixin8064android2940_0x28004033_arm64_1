package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes6.dex */
public class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168277f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168278g;

    public o0(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168278g = walletLqtDetailUI;
        this.f168275d = jSONObject;
        this.f168276e = qi4Var;
        this.f168277f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JSONObject jSONObject = this.f168275d;
        WalletLqtDetailUI walletLqtDetailUI = this.f168278g;
        qi4 qi4Var = this.f168276e;
        ViewGroup viewGroup = this.f168277f;
        WalletLqtDetailUI.L6(walletLqtDetailUI, jSONObject, qi4Var, viewGroup);
        com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, (String) viewGroup.getTag(), false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 2, 2, qi4Var.f408297f);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
