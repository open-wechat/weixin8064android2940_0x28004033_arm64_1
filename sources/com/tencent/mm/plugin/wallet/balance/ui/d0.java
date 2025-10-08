package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class d0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f167849a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167850b;

    public d0(WalletBalanceFetchUI walletBalanceFetchUI, o3 o3Var) {
        this.f167850b = walletBalanceFetchUI;
        this.f167849a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f167849a.z();
        ((WalletBaseUI) this.f167850b).mWcKeyboard.u();
    }
}
