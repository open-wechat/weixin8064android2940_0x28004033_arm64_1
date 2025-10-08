package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p6 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u6 f168309a;

    public p6(u6 u6Var) {
        this.f168309a = u6Var;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "save failed: %s", obj);
        u6 u6Var = this.f168309a;
        u6Var.f168381d.getClass();
        if (obj != null) {
            tw4.e1.s(u6Var.f168381d, obj instanceof String ? obj.toString() : u6Var.f168381d.getString(R.string.kpu), "", new o6(this));
        }
    }
}
