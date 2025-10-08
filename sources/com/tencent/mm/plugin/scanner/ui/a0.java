package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f150165d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f150166e;

    public a0(c0 c0Var, ImageView imageView, Bitmap bitmap) {
        this.f150165d = imageView;
        this.f150166e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f150166e;
        ImageView imageView = this.f150165d;
        imageView.setImageBitmap(bitmap);
        imageView.setBackgroundColor(0);
    }
}
