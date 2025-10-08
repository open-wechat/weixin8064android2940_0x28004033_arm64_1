package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public class l1 extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f140250a = false;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f140251b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f140252c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SliderSeekBar f140253d;

    public l1(SliderSeekBar sliderSeekBar, Drawable drawable, Drawable drawable2) {
        this.f140253d = sliderSeekBar;
        this.f140251b = drawable;
        this.f140252c = drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f140250a ? this.f140251b : this.f140252c;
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
        this.f140251b.setAlpha(i16);
        this.f140252c.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f140251b.setColorFilter(colorFilter);
        this.f140252c.setColorFilter(colorFilter);
    }
}
