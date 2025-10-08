package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class y3 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCheckPwdUI f170773a;

    public y3(WalletCheckPwdUI walletCheckPwdUI) {
        this.f170773a = walletCheckPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "verify code end: %s", Integer.valueOf(i16));
        Intent intent = new Intent();
        intent.putExtra("token", bundle.getString("key_jsapi_token"));
        intent.putExtra("key_process_result_code", i16);
        intent.setClass(this.f170773a.getContext(), WalletCheckPwdUI.class);
        intent.addFlags(536870912);
        intent.putExtra("key_process_is_stay", false);
        return intent;
    }
}
