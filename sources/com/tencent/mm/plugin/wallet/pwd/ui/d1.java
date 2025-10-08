package com.tencent.mm.plugin.wallet.pwd.ui;

/* loaded from: classes10.dex */
public class d1 implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLockCheckPwdUI f168970a;

    public d1(WalletLockCheckPwdUI walletLockCheckPwdUI) {
        this.f168970a = walletLockCheckPwdUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        WalletLockCheckPwdUI walletLockCheckPwdUI;
        String str;
        if (!z16 || (str = (walletLockCheckPwdUI = this.f168970a).f168896n) == null) {
            return;
        }
        if (str.equals("action.close_wallet_lock")) {
            walletLockCheckPwdUI.getClass();
            walletLockCheckPwdUI.doSceneForceProgress(new xe4.e(walletLockCheckPwdUI.f168891f.getText()));
            return;
        }
        if (walletLockCheckPwdUI.f168896n.equals("action.verify_paypwd")) {
            int i16 = walletLockCheckPwdUI.f168895m;
            if (i16 == 1) {
                i = 6;
            } else if (i16 != 2) {
                i = -1;
            }
            walletLockCheckPwdUI.f168892g = new jf4.x(walletLockCheckPwdUI.f168891f.getText(), i, walletLockCheckPwdUI.getPayReqKey());
            walletLockCheckPwdUI.doSceneForceProgress(walletLockCheckPwdUI.f168892g);
            return;
        }
        if (walletLockCheckPwdUI.f168896n.equals("action.touchlock_verify_by_paypwd")) {
            walletLockCheckPwdUI.doSceneForceProgress(new xe4.v(walletLockCheckPwdUI.f168891f.getText()));
        } else if (walletLockCheckPwdUI.f168896n.equals("action.touchlock_need_verify_paypwd")) {
            walletLockCheckPwdUI.f168892g = new jf4.x(walletLockCheckPwdUI.f168891f.getText(), walletLockCheckPwdUI.f168895m != 2 ? -1 : 8, walletLockCheckPwdUI.getPayReqKey());
            walletLockCheckPwdUI.doSceneForceProgress(walletLockCheckPwdUI.f168892g);
        }
    }
}
