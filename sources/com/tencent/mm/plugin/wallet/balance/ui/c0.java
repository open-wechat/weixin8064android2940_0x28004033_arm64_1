package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(WalletBalanceFetchUI walletBalanceFetchUI) {
        super(false);
        this.f167842d = walletBalanceFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        String str;
        String str2;
        WalletBalanceFetchUI walletBalanceFetchUI = this.f167842d;
        walletBalanceFetchUI.showCircleStWcKb();
        ArrayList arrayListJ = me4.f1.aa().da().j();
        rf4.f fVar = me4.f1.aa().da().f345173k;
        if (fVar != null) {
            String str3 = fVar.f345012i;
            str = fVar.f345011h;
            str2 = str3;
        } else {
            str = "";
            str2 = str;
        }
        if (arrayListJ == null) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "debit is null", null);
        }
        WalletBalanceFetchUI walletBalanceFetchUI2 = this.f167842d;
        walletBalanceFetchUI2.T6(walletBalanceFetchUI2.getContext(), arrayListJ, walletBalanceFetchUI.f167757f, str, str2, new p(this, arrayListJ), true);
    }
}
