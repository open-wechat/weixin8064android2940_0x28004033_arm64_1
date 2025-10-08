package com.tencent.mm.plugin.walletlock.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class h implements Runnable {
    public h(WalletLockSettingUI walletLockSettingUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            jd5.b.f(3);
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletLockSettingUI", "Remove AK after close wallet lock failed! " + e16.getMessage(), null);
        }
    }
}
