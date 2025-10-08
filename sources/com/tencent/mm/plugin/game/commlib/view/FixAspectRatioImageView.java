package com.tencent.mm.plugin.game.commlib.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import rd0.a;

/* loaded from: classes3.dex */
public class FixAspectRatioImageView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public int f131019f;

    /* renamed from: g, reason: collision with root package name */
    public int f131020g;

    /* renamed from: h, reason: collision with root package name */
    public float f131021h;

    /* renamed from: i, reason: collision with root package name */
    public int f131022i;

    /* renamed from: m, reason: collision with root package name */
    public int f131023m;

    /* renamed from: n, reason: collision with root package name */
    public int f131024n;

    /* renamed from: o, reason: collision with root package name */
    public int f131025o;

    /* renamed from: p, reason: collision with root package name */
    public int f131026p;

    public FixAspectRatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f131021h = 0.0f;
        this.f131022i = 0;
        this.f131023m = 0;
        this.f131024n = 0;
        this.f131025o = 0;
        this.f131026p = 0;
        p(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int iMax = Math.max(this.f131023m, this.f131025o) + Math.max(this.f131024n, this.f131026p);
        int iMax2 = Math.max(this.f131023m, this.f131024n) + Math.max(this.f131025o, this.f131026p);
        if (this.f131019f >= iMax && this.f131020g >= iMax2) {
            Path path = new Path();
            path.moveTo(this.f131023m, 0.0f);
            path.lineTo(this.f131019f - this.f131024n, 0.0f);
            int i16 = this.f131019f;
            path.quadTo(i16, 0.0f, i16, this.f131024n);
            path.lineTo(this.f131019f, this.f131020g - this.f131026p);
            int i17 = this.f131019f;
            int i18 = this.f131020g;
            path.quadTo(i17, i18, i17 - this.f131026p, i18);
            path.lineTo(this.f131025o, this.f131020g);
            path.quadTo(0.0f, this.f131020g, 0.0f, r1 - this.f131025o);
            path.lineTo(0.0f, this.f131023m);
            path.quadTo(0.0f, 0.0f, this.f131023m, 0.0f);
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.f131019f = getWidth();
        this.f131020g = getHeight();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f131021h == 0.0f) {
            super.onMeasure(i16, i17);
            return;
        }
        int size = View.MeasureSpec.getSize(i16);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (this.f131021h * size), 1073741824));
    }

    public final void p(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f344363a, i16, 0);
        this.f131021h = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        this.f131022i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        this.f131023m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.f131024n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
        this.f131025o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        this.f131026p = dimensionPixelOffset;
        int i17 = this.f131023m;
        if (i17 == 0) {
            i17 = this.f131022i;
        }
        this.f131023m = i17;
        int i18 = this.f131024n;
        if (i18 == 0) {
            i18 = this.f131022i;
        }
        this.f131024n = i18;
        int i19 = this.f131025o;
        if (i19 == 0) {
            i19 = this.f131022i;
        }
        this.f131025o = i19;
        if (dimensionPixelOffset == 0) {
            dimensionPixelOffset = this.f131022i;
        }
        this.f131026p = dimensionPixelOffset;
        typedArrayObtainStyledAttributes.recycle();
    }

    public FixAspectRatioImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f131021h = 0.0f;
        this.f131022i = 0;
        this.f131023m = 0;
        this.f131024n = 0;
        this.f131025o = 0;
        this.f131026p = 0;
        p(context, attributeSet, i16);
    }
}
