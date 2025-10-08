package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RealNameBundle f170265d;

    /* renamed from: e */
    public final /* synthetic */ WalletBankcardIdUI f170266e;

    public h1(WalletBankcardIdUI walletBankcardIdUI, RealNameBundle realNameBundle) {
        this.f170266e = walletBankcardIdUI;
        this.f170265d = realNameBundle;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RealNameBundle realNameBundle;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletBankcardIdUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11353, 2, 0);
        WalletBankcardIdUI walletBankcardIdUI = this.f170266e;
        com.tencent.mm.wallet_core.ui.r1.E0(walletBankcardIdUI, (!walletBankcardIdUI.f169837p || (realNameBundle = this.f170265d) == null || com.tencent.mm.sdk.platformtools.x8.K0(realNameBundle.f169404d)) ? ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().q() : realNameBundle.f169404d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletBankcardIdUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
