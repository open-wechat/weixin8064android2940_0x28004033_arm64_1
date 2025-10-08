package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.R;
import wq4.ya5;

/* loaded from: classes10.dex */
public class s6 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u6 f168351a;

    public s6(u6 u6Var) {
        this.f168351a = u6Var;
    }

    @Override // e65.e
    public void a(Object obj) {
        u6 u6Var = this.f168351a;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = u6Var.f168381d;
        boolean zA = false;
        walletLqtSaveFetchUI.f168043r1 = false;
        walletLqtSaveFetchUI.getClass();
        if (obj != null) {
            boolean z16 = obj instanceof ya5;
            if (z16) {
                ya5 ya5Var = (ya5) obj;
                zA = w95.t.a(u6Var.f168381d, null, 1000, ya5Var.f415054d, ya5Var.f415055e);
            }
            if (zA) {
                return;
            }
            tw4.e1.s(u6Var.f168381d, obj instanceof String ? obj.toString() : z16 ? ((ya5) obj).f415055e : u6Var.f168381d.getString(R.string.kpu), "", new r6(this));
        }
    }
}
