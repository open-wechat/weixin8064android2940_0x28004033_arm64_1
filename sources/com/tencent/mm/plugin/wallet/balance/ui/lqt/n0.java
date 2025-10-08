package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.kinda.gen.ITransmitKvData;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes10.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168261f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168262g;

    public n0(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168262g = walletLqtDetailUI;
        this.f168259d = jSONObject;
        this.f168260e = qi4Var;
        this.f168261f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt hhc plan detail", null);
        WalletLqtDetailUI.L6(this.f168262g, this.f168259d, this.f168260e, this.f168261f);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("HHCPlanDetailUseCase", ITransmitKvData.create(), new m0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
