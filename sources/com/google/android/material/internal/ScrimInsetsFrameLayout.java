package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import g4.d1;
import g4.o1;
import g4.v2;
import java.util.WeakHashMap;
import l9.a;
import v9.d0;
import v9.x;

/* loaded from: classes12.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: d */
    public final Drawable f26151d;

    /* renamed from: e */
    public Rect f26152e;

    /* renamed from: f */
    public final Rect f26153f;

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(v2 v2Var) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f26152e == null || (drawable = this.f26151d) == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        int i16 = this.f26152e.top;
        Rect rect = this.f26153f;
        rect.set(0, 0, width, i16);
        drawable.setBounds(rect);
        drawable.draw(canvas);
        rect.set(0, height - this.f26152e.bottom, width, height);
        drawable.setBounds(rect);
        drawable.draw(canvas);
        Rect rect2 = this.f26152e;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        drawable.setBounds(rect);
        drawable.draw(canvas);
        Rect rect3 = this.f26152e;
        rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
        drawable.setBounds(rect);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f26151d;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f26151d;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26153f = new Rect();
        TypedArray typedArrayD = d0.d(context, attributeSet, a.f296767q, i16, R.style.v7, new int[0]);
        this.f26151d = typedArrayD.getDrawable(0);
        typedArrayD.recycle();
        setWillNotDraw(true);
        x xVar = new x(this);
        WeakHashMap weakHashMap = o1.f235921a;
        d1.u(this, xVar);
    }
}
