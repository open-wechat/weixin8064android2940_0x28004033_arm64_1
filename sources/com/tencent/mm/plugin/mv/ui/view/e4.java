package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* loaded from: classes10.dex */
public class e4 extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f143015a = false;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f143016b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f143017c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SliderSeekBar f143018d;

    public e4(SliderSeekBar sliderSeekBar, Drawable drawable, Drawable drawable2) {
        this.f143018d = sliderSeekBar;
        this.f143016b = drawable;
        this.f143017c = drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f143015a ? this.f143016b : this.f143017c;
        if (!getBounds().equals(drawable.getBounds())) {
            drawable.setBounds(getBounds());
        }
        drawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f143016b.setAlpha(i16);
        this.f143017c.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f143016b.setColorFilter(colorFilter);
        this.f143017c.setColorFilter(colorFilter);
    }
}
