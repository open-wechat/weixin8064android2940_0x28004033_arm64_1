package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOpenViewProxyUI f171154d;

    public o0(WalletOpenViewProxyUI walletOpenViewProxyUI, boolean z16) {
        this.f171154d = walletOpenViewProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        WalletOpenViewProxyUI walletOpenViewProxyUI = this.f171154d;
        intent.putExtra("closeWebView", (String) ((HashMap) walletOpenViewProxyUI.f171083g).get("closeWebView"));
        walletOpenViewProxyUI.setResult(-1, intent);
        walletOpenViewProxyUI.finish();
    }
}
