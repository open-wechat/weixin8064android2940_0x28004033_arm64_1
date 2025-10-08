package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.R;
import wq4.ya5;

/* loaded from: classes10.dex */
public class t7 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168366a;

    public t7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168366a = walletLqtSaveFetchUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168366a;
        boolean zA = false;
        walletLqtSaveFetchUI.f168043r1 = false;
        walletLqtSaveFetchUI.getClass();
        walletLqtSaveFetchUI.hideLoading();
        if (obj != null) {
            boolean z16 = obj instanceof ya5;
            if (z16) {
                ya5 ya5Var = (ya5) obj;
                zA = w95.t.a(walletLqtSaveFetchUI, null, 1000, ya5Var.f415054d, ya5Var.f415055e);
            }
            if (zA) {
                return;
            }
            tw4.e1.s(walletLqtSaveFetchUI, obj instanceof String ? obj.toString() : z16 ? ((ya5) obj).f415055e : walletLqtSaveFetchUI.getString(R.string.kpu), "", new s7(this));
        }
    }
}
