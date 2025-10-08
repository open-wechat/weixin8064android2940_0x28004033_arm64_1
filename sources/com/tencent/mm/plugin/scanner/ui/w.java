package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f150320d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f150321e;

    public w(x xVar, ImageView imageView, Bitmap bitmap) {
        this.f150320d = imageView;
        this.f150321e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f150321e;
        ImageView imageView = this.f150320d;
        imageView.setImageBitmap(bitmap);
        imageView.setBackgroundColor(0);
    }
}
