package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f134280d;

    /* renamed from: e */
    public final /* synthetic */ String f134281e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f134282f;

    public b0(c0 c0Var, ImageView imageView, String str, Bitmap bitmap) {
        this.f134280d = imageView;
        this.f134281e = str;
        this.f134282f = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        ImageView imageView = this.f134280d;
        if (imageView.getTag() == null || !imageView.getTag().equals(this.f134281e) || (bitmap = this.f134282f) == null || bitmap.isRecycled()) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }
}
