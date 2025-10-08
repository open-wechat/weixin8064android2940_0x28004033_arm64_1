package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdNewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class t3 implements com.tencent.mm.plugin.wallet_core.ui.r3 {

    /* renamed from: a */
    public final WalletCheckPwdNewUI f143927a;

    public t3(WalletCheckPwdNewUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f143927a = activity;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.r3
    public void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEnableUIC", "do offline enable token cgi", null);
        WalletCheckPwdNewUI walletCheckPwdNewUI = this.f143927a;
        walletCheckPwdNewUI.showLoading();
        kotlin.jvm.internal.o.d(str);
        ma5.g gVarJ = new nd3.a(str).j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new s3(this)).m(walletCheckPwdNewUI);
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.r3
    public boolean onClickClose() {
        return false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.r3
    public void onCreate() {
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.r3
    public void onDestroy() {
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.r3
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
