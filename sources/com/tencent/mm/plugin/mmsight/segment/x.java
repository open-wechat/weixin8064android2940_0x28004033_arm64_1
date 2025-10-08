package com.tencent.mm.plugin.mmsight.segment;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final Bitmap f140296d;

    /* renamed from: e */
    public final ImageView f140297e;

    /* renamed from: f */
    public final y f140298f;

    public x(RecyclerThumbSeekBar recyclerThumbSeekBar, Bitmap bitmap, ImageView imageView, y yVar) {
        this.f140296d = bitmap;
        this.f140297e = imageView;
        this.f140298f = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView;
        Bitmap bitmap = this.f140296d;
        if (bitmap == null || bitmap.isRecycled()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bitmap == null);
            m2.j("RecyclerThumbSeekBar", "bitmap is null %b in DrawBitmapOnViewTask", objArr);
            return;
        }
        y yVar = this.f140298f;
        if (yVar == null || yVar.f140303f || (imageView = this.f140297e) == null) {
            m2.j("RecyclerThumbSeekBar", "bitmap in DrawBitmapOnViewTask", null);
            return;
        }
        imageView.setTag(null);
        ObjectAnimator.ofInt(imageView, "imageAlpha", 50, 255).setDuration(200L).start();
        imageView.setImageBitmap(bitmap);
    }
}
