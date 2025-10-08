package com.tencent.mm.plugin.walletlock.model;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final /* synthetic */ class l$$b implements mq4.i {
    @Override // mq4.i
    public final void onKindaBusinessCallback(Intent intent) {
        m2.j("MicroMsg.WalletLockManager", "pattern lock verify retcode is %s", Integer.valueOf(intent.getIntExtra("retCode", -1)));
    }
}
