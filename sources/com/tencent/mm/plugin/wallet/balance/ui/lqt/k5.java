package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f168220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f168221e;

    public k5(l5 l5Var, Bitmap bitmap) {
        this.f168221e = l5Var;
        this.f168220d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView;
        l5 l5Var = this.f168221e;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = l5Var.f168243d;
        if (walletLqtSaveFetchUI.V == null || (imageView = walletLqtSaveFetchUI.f168037p) == null || imageView.getTag() == null || !l5Var.f168243d.f168037p.getTag().equals(l5Var.f168243d.V.field_bindSerial)) {
            return;
        }
        l5Var.f168243d.f168037p.setImageBitmap(this.f168220d);
    }
}
