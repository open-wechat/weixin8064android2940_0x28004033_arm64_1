package com.tencent.mm.ui.widget.imageview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CImageView;
import s55.a;

/* loaded from: classes10.dex */
public class WeImageView extends X2CImageView {

    /* renamed from: f, reason: collision with root package name */
    public int f198726f;

    /* renamed from: g, reason: collision with root package name */
    public float f198727g;

    /* renamed from: h, reason: collision with root package name */
    public int f198728h;

    /* renamed from: i, reason: collision with root package name */
    public int f198729i;

    /* renamed from: m, reason: collision with root package name */
    public int f198730m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f198731n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f198732o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f198733p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f198734q;

    public WeImageView(Context context) throws Resources.NotFoundException {
        super(context);
        this.f198727g = 1.0f;
        this.f198729i = 255;
        this.f198730m = 255;
        this.f198731n = true;
        this.f198732o = false;
        this.f198733p = true;
        this.f198734q = false;
        p(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int i16 = this.f198729i;
        if (isPressed()) {
            i16 = 127;
        } else if (isEnabled()) {
            i16 = this.f198729i;
        }
        if (!isEnabled() || !isFocusable()) {
            i16 = 255;
        }
        if (isPressed() && this.f198734q) {
            i16 = (int) (this.f198729i * 0.5d);
        }
        if (i16 != this.f198730m) {
            this.f198730m = i16;
            if (getDrawable() != null) {
                getDrawable().setAlpha(i16);
            }
        }
    }

    public int getIconColor() {
        return this.f198726f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f198732o && this.f198731n) {
            getDrawable().mutate().clearColorFilter();
            this.f198732o = false;
            this.f198731n = false;
            return;
        }
        if (!this.f198733p && getDrawable() != null && this.f198731n) {
            getDrawable().mutate().clearColorFilter();
            this.f198731n = false;
            return;
        }
        if (this.f198733p && getDrawable() != null && this.f198731n) {
            int i16 = this.f198726f;
            int i17 = i16 != 0 ? (16777215 & i16) | (-16777216) : i16;
            int iAlpha = Color.alpha(i16);
            float f16 = this.f198727g;
            if (f16 != 1.0f) {
                iAlpha = (int) (f16 * 255.0f);
            }
            getDrawable().mutate().setColorFilter(new PorterDuffColorFilter(i17, PorterDuff.Mode.SRC_ATOP));
            if (this.f198726f != 0) {
                this.f198729i = iAlpha;
                getDrawable().setAlpha(iAlpha);
            }
            this.f198731n = false;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getContentDescription() != null || isClickable()) {
            return;
        }
        setImportantForAccessibility(2);
    }

    public final void p(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int color = context.getResources().getColor(R.color.FG_0);
        this.f198728h = color;
        if (attributeSet == null) {
            this.f198726f = color;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352120v);
        this.f198726f = typedArrayObtainStyledAttributes.getColor(1, this.f198728h);
        this.f198727g = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void r(int i16, float f16) {
        this.f198726f = i16;
        this.f198727g = f16;
        this.f198731n = true;
        invalidate();
    }

    public void s(int i16, int i17) {
        setImageResource(i16);
        setIconColor(getContext().getResources().getColor(i17));
    }

    public void setClearColorFilter(boolean z16) {
        this.f198732o = z16;
        this.f198731n = true;
        invalidate();
    }

    public void setEnableColorFilter(boolean z16) {
        if (this.f198733p != z16) {
            this.f198733p = z16;
            this.f198731n = true;
            invalidate();
        }
    }

    public void setEnableHighlight(boolean z16) {
        this.f198734q = z16;
    }

    public void setIconAlpha(float f16) {
        this.f198727g = f16;
        this.f198731n = true;
        invalidate();
    }

    public void setIconColor(int i16) {
        this.f198726f = i16;
        this.f198731n = true;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i16) {
        super.setImageResource(i16);
        setIconColor(this.f198726f);
    }

    public WeImageView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f198727g = 1.0f;
        this.f198729i = 255;
        this.f198730m = 255;
        this.f198731n = true;
        this.f198732o = false;
        this.f198733p = true;
        this.f198734q = false;
        p(context, attributeSet);
    }

    public WeImageView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f198727g = 1.0f;
        this.f198729i = 255;
        this.f198730m = 255;
        this.f198731n = true;
        this.f198732o = false;
        this.f198733p = true;
        this.f198734q = false;
        p(context, attributeSet);
    }
}
