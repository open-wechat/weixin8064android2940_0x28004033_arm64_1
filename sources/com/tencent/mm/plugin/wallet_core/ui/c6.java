package com.tencent.mm.plugin.wallet_core.ui;

import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f170143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170144e;

    public c6(WalletOrderInfoNewUI walletOrderInfoNewUI, ImageView imageView) {
        this.f170144e = walletOrderInfoNewUI;
        this.f170143d = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView = this.f170143d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170144e;
        layoutParams.width = walletOrderInfoNewUI.R.getWidth();
        layoutParams.height = walletOrderInfoNewUI.R.getHeight();
        imageView.setLayoutParams(layoutParams);
    }
}
