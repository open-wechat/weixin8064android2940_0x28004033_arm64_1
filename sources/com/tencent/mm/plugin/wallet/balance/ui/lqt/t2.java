package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import wq4.az4;

/* loaded from: classes10.dex */
public class t2 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f168354a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dialog f168355b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168356c;

    public t2(WalletLqtPlanAddUI walletLqtPlanAddUI, boolean z16, Dialog dialog) {
        this.f168356c = walletLqtPlanAddUI;
        this.f168354a = z16;
        this.f168355b = dialog;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void a(Object obj) throws Throwable {
        az4 az4Var = (az4) obj;
        if (az4Var != null) {
            WalletLqtPlanAddUI.O6(this.f168356c, az4Var, this.f168354a);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) throws Throwable {
        az4 az4Var = (az4) obj;
        Dialog dialog = this.f168355b;
        if (dialog != null) {
            dialog.dismiss();
        }
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168356c;
        if (az4Var == null) {
            rf4.j0.b(0, 0).a(walletLqtPlanAddUI.getContext(), true);
            return;
        }
        int i18 = az4Var.f395173d;
        if (i18 == 0) {
            WalletLqtPlanAddUI.O6(walletLqtPlanAddUI, az4Var, this.f168354a);
        } else {
            rf4.j0.c(i18, az4Var.f395174e).a(walletLqtPlanAddUI.getContext(), true);
        }
    }
}
