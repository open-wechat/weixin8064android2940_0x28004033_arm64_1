package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class u1 implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ ImageView f168497d;

    /* renamed from: e */
    public final /* synthetic */ WalletBalanceSaveUI f168498e;

    public u1(WalletBalanceSaveUI walletBalanceSaveUI, ImageView imageView) {
        this.f168498e = walletBalanceSaveUI;
        this.f168497d = imageView;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        x3.h(new t1(this, bitmap));
    }
}
