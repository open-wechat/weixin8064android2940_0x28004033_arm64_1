package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import l9.a;
import v9.d0;

/* loaded from: classes12.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {
    public boolean A;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f26145v;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f26146w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f26147x;

    /* renamed from: y, reason: collision with root package name */
    public int f26148y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f26149z;

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f26145v;
        if (drawable != null) {
            if (this.A) {
                this.A = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z16 = this.f26149z;
                Rect rect = this.f26146w;
                if (z16) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i16 = this.f26148y;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f26147x;
                Gravity.apply(i16, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f16, float f17) {
        super.drawableHotspotChanged(f16, f17);
        Drawable drawable = this.f26145v;
        if (drawable != null) {
            drawable.setHotspot(f16, f17);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f26145v;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f26145v.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f26145v;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f26148y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f26145v;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.A = z16 | this.A;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.A = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f26145v;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f26145v);
            }
            this.f26145v = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f26148y == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i16) {
        if (this.f26148y != i16) {
            if ((8388615 & i16) == 0) {
                i16 |= 8388611;
            }
            if ((i16 & 112) == 0) {
                i16 |= 48;
            }
            this.f26148y = i16;
            if (i16 == 119 && this.f26145v != null) {
                this.f26145v.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f26145v;
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26146w = new Rect();
        this.f26147x = new Rect();
        this.f26148y = 119;
        this.f26149z = true;
        this.A = false;
        TypedArray typedArrayD = d0.d(context, attributeSet, a.f296763m, i16, 0, new int[0]);
        this.f26148y = typedArrayD.getInt(1, this.f26148y);
        Drawable drawable = typedArrayD.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f26149z = typedArrayD.getBoolean(2, true);
        typedArrayD.recycle();
    }
}
