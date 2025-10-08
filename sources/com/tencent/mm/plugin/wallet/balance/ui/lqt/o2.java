package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes6.dex */
public class o2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168284g;

    public o2(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168284g = walletLqtDetailUI;
        this.f168281d = jSONObject;
        this.f168282e = qi4Var;
        this.f168283f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt plan home", null);
        JSONObject jSONObject = this.f168281d;
        ViewGroup viewGroup = this.f168283f;
        WalletLqtDetailUI walletLqtDetailUI = this.f168284g;
        qi4 qi4Var = this.f168282e;
        WalletLqtDetailUI.L6(walletLqtDetailUI, jSONObject, qi4Var, viewGroup);
        Intent intent = new Intent(walletLqtDetailUI.getContext(), (Class<?>) WalletLqtPlanBeforeHomeUI.class);
        WalletLqtDetailUI walletLqtDetailUI2 = this.f168284g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(walletLqtDetailUI2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        walletLqtDetailUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(walletLqtDetailUI2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 2, 1, "", "", Integer.valueOf(qi4Var.f408298g));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
