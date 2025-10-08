package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class h implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ ImageView f167866d;

    /* renamed from: e */
    public final /* synthetic */ WalletBalanceFetchUI f167867e;

    public h(WalletBalanceFetchUI walletBalanceFetchUI, ImageView imageView) {
        this.f167867e = walletBalanceFetchUI;
        this.f167866d = imageView;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        x3.h(new g(this, bitmap));
    }
}
