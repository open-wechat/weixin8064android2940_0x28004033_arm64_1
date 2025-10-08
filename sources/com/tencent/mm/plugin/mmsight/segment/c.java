package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public class c extends Drawable {

    /* renamed from: a */
    public boolean f140187a = false;

    /* renamed from: b */
    public final Drawable f140188b;

    /* renamed from: c */
    public final Drawable f140189c;

    /* renamed from: d */
    public final /* synthetic */ EditSliderSeekBar f140190d;

    public c(EditSliderSeekBar editSliderSeekBar, Drawable drawable, Drawable drawable2) {
        this.f140190d = editSliderSeekBar;
        this.f140188b = drawable;
        this.f140189c = drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f140187a ? this.f140188b : this.f140189c;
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
        this.f140188b.setAlpha(i16);
        this.f140189c.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f140188b.setColorFilter(colorFilter);
        this.f140189c.setColorFilter(colorFilter);
    }
}
