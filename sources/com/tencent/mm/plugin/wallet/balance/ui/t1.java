package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f168490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f168491e;

    public t1(u1 u1Var, Bitmap bitmap) {
        this.f168491e = u1Var;
        this.f168490d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView;
        u1 u1Var = this.f168491e;
        if (u1Var.f168498e.f167805g == null || (imageView = u1Var.f168497d) == null || imageView.getTag() == null || !u1Var.f168497d.getTag().equals(u1Var.f168498e.f167805g.field_bindSerial)) {
            return;
        }
        u1Var.f168497d.setImageBitmap(this.f168490d);
    }
}
