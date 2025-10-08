package com.tencent.mm.ui.blur;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import hh0.a;
import yw4.d;
import yw4.f;
import yw4.h;

/* loaded from: classes7.dex */
public class BlurView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public f f186391d;

    /* renamed from: e, reason: collision with root package name */
    public int f186392e;

    /* renamed from: f, reason: collision with root package name */
    public float f186393f;

    /* renamed from: g, reason: collision with root package name */
    public final Path f186394g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f186395h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f186396i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f186397m;

    public BlurView(Context context) {
        super(context);
        this.f186391d = new h(this);
        this.f186393f = 0.0f;
        this.f186394g = new Path();
        this.f186395h = new RectF();
        this.f186397m = false;
        a(null, 0);
    }

    private void setBlurController(f fVar) {
        this.f186391d.destroy();
        this.f186391d = fVar;
    }

    public final void a(AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f261572b, i16, 0);
        this.f186392e = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
    }

    public BlurView b(int i16) {
        this.f186391d.e(i16);
        return this;
    }

    public BlurView c(ViewGroup viewGroup) {
        d dVar = new d(this, viewGroup);
        setBlurController(dVar);
        if (!isHardwareAccelerated()) {
            dVar.i(false);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f186391d.b(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f186393f != 0.0f) {
            Path path = this.f186394g;
            path.reset();
            if (this.f186397m) {
                float f16 = this.f186393f;
                this.f186396i = new float[]{f16, f16, f16, f16, f16, f16, f16, f16};
            } else {
                float f17 = this.f186393f;
                this.f186396i = new float[]{f17, f17, f17, f17, 0.0f, 0.0f, 0.0f, 0.0f};
            }
            RectF rectF = this.f186395h;
            rectF.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            path.addRoundRect(rectF, this.f186396i, Path.Direction.CCW);
            canvas.clipPath(path);
        }
        if (!canvas.isHardwareAccelerated()) {
            if (isHardwareAccelerated()) {
                return;
            }
            super.draw(canvas);
        } else {
            this.f186391d.a(canvas);
            int i16 = this.f186392e;
            if (i16 != 0) {
                canvas.drawColor(i16);
            }
            super.draw(canvas);
        }
    }

    public f getBlurController() {
        return this.f186391d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated()) {
            this.f186391d.i(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f186391d.i(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f186391d.f();
    }

    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186391d = new h(this);
        this.f186393f = 0.0f;
        this.f186394g = new Path();
        this.f186395h = new RectF();
        this.f186397m = false;
        a(attributeSet, 0);
    }

    public BlurView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f186391d = new h(this);
        this.f186393f = 0.0f;
        this.f186394g = new Path();
        this.f186395h = new RectF();
        this.f186397m = false;
        a(attributeSet, i16);
    }
}
