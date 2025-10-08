package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f6 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f168156a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168157b;

    public f6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, ArrayList arrayList) {
        this.f168157b = walletLqtSaveFetchUI;
        this.f168156a = arrayList;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f168157b, 1, false);
        i1Var.f198461i = new d6(this);
        i1Var.f198469q = new e6(this);
        i1Var.u();
    }
}
