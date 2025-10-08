package com.tencent.mm.ui.widget.imageview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CAppCompatImageButton;
import s55.a;

/* loaded from: classes12.dex */
public class WeImageButton extends X2CAppCompatImageButton {

    /* renamed from: f */
    public int f198719f;

    /* renamed from: g */
    public int f198720g;

    /* renamed from: h */
    public float f198721h;

    /* renamed from: i */
    public int f198722i;

    /* renamed from: m */
    public int f198723m;

    /* renamed from: n */
    public boolean f198724n;

    /* renamed from: o */
    public final boolean f198725o;

    public WeImageButton(Context context) throws Resources.NotFoundException {
        super(context, null);
        this.f198721h = 1.0f;
        this.f198722i = 255;
        this.f198723m = 255;
        this.f198724n = true;
        this.f198725o = true;
        c(context, null);
    }

    public final void c(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int color = context.getResources().getColor(R.color.FG_0);
        this.f198720g = color;
        if (attributeSet == null) {
            this.f198719f = color;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352119u);
        this.f198719f = typedArrayObtainStyledAttributes.getColor(1, this.f198720g);
        this.f198721h = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int i16 = this.f198722i;
        if (isPressed()) {
            i16 = 127;
        } else if (isEnabled()) {
            i16 = this.f198722i;
        }
        if (!isEnabled() || !isFocusable()) {
            i16 = 255;
        }
        if (i16 != this.f198723m) {
            this.f198723m = i16;
            if (getDrawable() != null) {
                getDrawable().setAlpha(i16);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z16 = this.f198725o;
        if (!z16 && getDrawable() != null && this.f198724n) {
            getDrawable().clearColorFilter();
            this.f198724n = false;
            return;
        }
        if (z16 && getDrawable() != null && this.f198724n) {
            int i16 = this.f198719f;
            int i17 = i16 != 0 ? (16777215 & i16) | (-16777216) : i16;
            int iAlpha = Color.alpha(i16);
            float f16 = this.f198721h;
            if (f16 != 1.0f) {
                iAlpha = (int) (f16 * 255.0f);
            }
            getDrawable().setColorFilter(new PorterDuffColorFilter(i17, PorterDuff.Mode.SRC_ATOP));
            if (this.f198719f != 0) {
                this.f198722i = iAlpha;
                getDrawable().setAlpha(iAlpha);
            }
            this.f198724n = false;
        }
    }

    public void setIconColor(int i16) {
        this.f198719f = i16;
        this.f198724n = true;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i16) {
        super.setImageResource(i16);
        setIconColor(this.f198719f);
    }

    public WeImageButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f198721h = 1.0f;
        this.f198722i = 255;
        this.f198723m = 255;
        this.f198724n = true;
        this.f198725o = true;
        c(context, attributeSet);
    }

    public WeImageButton(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f198721h = 1.0f;
        this.f198722i = 255;
        this.f198723m = 255;
        this.f198724n = true;
        this.f198725o = true;
        c(context, attributeSet);
    }
}
