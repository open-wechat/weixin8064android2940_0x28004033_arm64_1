package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.SeekBar;

/* loaded from: classes13.dex */
public final class ud implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122160e;

    public ud(FinderSelectCoverUI finderSelectCoverUI, Bitmap bitmap) {
        this.f122159d = finderSelectCoverUI;
        this.f122160e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f122159d;
        if (finderSelectCoverUI.i7()) {
            ImageView imageView = finderSelectCoverUI.G;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("thumbImageView");
                throw null;
            }
            Bitmap bitmap = finderSelectCoverUI.T;
            if (bitmap == null) {
                kotlin.jvm.internal.o.o("thumbBitmap");
                throw null;
            }
            imageView.setImageBitmap(bitmap);
        } else if (finderSelectCoverUI.F1) {
            SeekBar seekBar = finderSelectCoverUI.C;
            if (seekBar == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            Resources resources = finderSelectCoverUI.getResources();
            Bitmap bitmap2 = finderSelectCoverUI.T;
            if (bitmap2 == null) {
                kotlin.jvm.internal.o.o("thumbBitmap");
                throw null;
            }
            seekBar.setThumb(new BitmapDrawable(resources, bitmap2));
            SeekBar seekBar2 = finderSelectCoverUI.C;
            if (seekBar2 == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            seekBar2.setThumbOffset(0);
            finderSelectCoverUI.F1 = false;
        } else {
            SeekBar seekBar3 = finderSelectCoverUI.C;
            if (seekBar3 == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            Drawable thumb = seekBar3.getThumb();
            if (thumb != null) {
                thumb.invalidateSelf();
            }
        }
        Bitmap bitmapX6 = finderSelectCoverUI.X6();
        if (bitmapX6 != null) {
            FinderSelectCoverUI.V6(finderSelectCoverUI, bitmapX6);
        }
        ImageView imageView2 = finderSelectCoverUI.f121029s;
        if (imageView2 != null) {
            imageView2.setImageBitmap(this.f122160e);
        } else {
            kotlin.jvm.internal.o.o("cropBlurView");
            throw null;
        }
    }
}
