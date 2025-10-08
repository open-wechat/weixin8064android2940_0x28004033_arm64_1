package com.tencent.mm.plugin.mmsight.segment;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final Bitmap f140191d;

    /* renamed from: e */
    public final ImageView f140192e;

    /* renamed from: f */
    public final d0 f140193f;

    public c0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend, Bitmap bitmap, ImageView imageView, d0 d0Var) {
        this.f140191d = bitmap;
        this.f140192e = imageView;
        this.f140193f = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView;
        Bitmap bitmap = this.f140191d;
        if (bitmap == null || bitmap.isRecycled()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bitmap == null);
            m2.j("RecyclerThumbSeekBar", "bitmap is null %b in DrawBitmapOnViewTask", objArr);
            return;
        }
        d0 d0Var = this.f140193f;
        if (d0Var == null || d0Var.f140202h || (imageView = this.f140192e) == null) {
            m2.j("RecyclerThumbSeekBar", "bitmap in DrawBitmapOnViewTask", null);
            return;
        }
        imageView.setTag(null);
        ObjectAnimator.ofInt(imageView, "imageAlpha", 50, 255).setDuration(200L).start();
        imageView.setImageBitmap(bitmap);
    }
}
