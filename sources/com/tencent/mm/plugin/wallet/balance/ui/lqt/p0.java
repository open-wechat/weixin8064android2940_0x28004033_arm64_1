package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes6.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168295f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168296g;

    public p0(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168296g = walletLqtDetailUI;
        this.f168293d = jSONObject;
        this.f168294e = qi4Var;
        this.f168295f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JSONObject jSONObject = this.f168293d;
        ViewGroup viewGroup = this.f168295f;
        WalletLqtDetailUI walletLqtDetailUI = this.f168296g;
        qi4 qi4Var = this.f168294e;
        WalletLqtDetailUI.L6(walletLqtDetailUI, jSONObject, qi4Var, viewGroup);
        com.tencent.mm.wallet_core.ui.r1.d0(qi4Var.f408300i, qi4Var.f408297f, 0, 1061);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 2, 2, qi4Var.f408297f, qi4Var.f408300i);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
