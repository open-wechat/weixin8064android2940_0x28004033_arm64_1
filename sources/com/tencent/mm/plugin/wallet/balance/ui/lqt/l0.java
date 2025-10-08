package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.kinda.gen.ITransmitKvData;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.qi4;

/* loaded from: classes10.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f168231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qi4 f168232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168233f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168234g;

    public l0(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        this.f168234g = walletLqtDetailUI;
        this.f168231d = jSONObject;
        this.f168232e = qi4Var;
        this.f168233f = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt hhc make plan", null);
        WalletLqtDetailUI.L6(this.f168234g, this.f168231d, this.f168232e, this.f168233f);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("HHCMakePlanUseCase", ITransmitKvData.create(), new k0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
