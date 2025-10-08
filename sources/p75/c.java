package p75;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a */
    public final View f325667a;

    /* renamed from: b */
    public boolean f325668b;

    /* renamed from: c */
    public int f325669c;

    /* renamed from: d */
    public float f325670d;

    /* renamed from: e */
    public float f325671e;

    /* renamed from: f */
    public float f325672f;

    /* renamed from: g */
    public float f325673g;

    /* renamed from: h */
    public float f325674h;

    /* renamed from: i */
    public int f325675i;

    /* renamed from: j */
    public int f325676j;

    /* renamed from: k */
    public int f325677k;

    /* renamed from: l */
    public int f325678l;

    /* renamed from: m */
    public float f325679m;

    /* renamed from: n */
    public float f325680n;

    /* renamed from: o */
    public final g f325681o;

    /* renamed from: p */
    public final g f325682p;

    public c(View view) {
        o.g(view, "view");
        this.f325667a = view;
        this.f325668b = true;
        this.f325672f = 1.0f;
        this.f325681o = h.a(a.f325665d);
        this.f325682p = h.a(b.f325666d);
    }

    public void a(Canvas canvas) {
        float fAbs;
        float fAbs2;
        float f16;
        float fAbs3;
        if (!this.f325668b || canvas == null) {
            return;
        }
        View view = this.f325667a;
        this.f325679m = view.getMeasuredWidth();
        this.f325680n = view.getMeasuredHeight();
        float f17 = this.f325672f;
        float f18 = this.f325673g;
        if (f18 == 0.0f) {
            fAbs = this.f325671e * f17;
            fAbs2 = this.f325679m - fAbs;
        } else if (f18 < 0.0f) {
            fAbs = (this.f325671e * f17) - Math.abs(f18);
            fAbs2 = (this.f325679m - (this.f325671e * f17)) - Math.abs(this.f325673g);
        } else if (f18 > 0.0f) {
            float f19 = this.f325671e * f17;
            fAbs2 = Math.abs(f18) + (this.f325679m - f19);
            fAbs = f19;
        } else {
            fAbs = 0.0f;
            fAbs2 = 0.0f;
        }
        float f26 = this.f325674h;
        if (f26 == 0.0f) {
            f16 = f17 * this.f325671e;
            fAbs3 = this.f325680n - f16;
        } else if (f26 < 0.0f) {
            float fAbs4 = (this.f325671e * f17) - Math.abs(f26);
            fAbs3 = (this.f325680n - (f17 * this.f325671e)) - Math.abs(this.f325674h);
            f16 = fAbs4;
        } else if (f26 > 0.0f) {
            f16 = f17 * this.f325671e;
            fAbs3 = Math.abs(f26) + (this.f325680n - f16);
        } else {
            f16 = 0.0f;
            fAbs3 = 0.0f;
        }
        g gVar = this.f325681o;
        Paint paint = (Paint) ((n) gVar).getValue();
        paint.setColor(this.f325669c);
        paint.setAntiAlias(true);
        if (this.f325671e > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(this.f325671e, BlurMaskFilter.Blur.OUTER));
        }
        g gVar2 = this.f325682p;
        ((RectF) ((n) gVar2).getValue()).set(fAbs, f16, fAbs2, fAbs3);
        if (this.f325670d == 0.0f) {
            canvas.drawRect((RectF) ((n) gVar2).getValue(), (Paint) ((n) gVar).getValue());
            return;
        }
        RectF rectF = (RectF) ((n) gVar2).getValue();
        float f27 = this.f325670d;
        canvas.drawRoundRect(rectF, f27, f27, (Paint) ((n) gVar).getValue());
    }

    public final void b() {
        float f16 = this.f325673g;
        if (f16 > 0.0f) {
            this.f325676j = (int) (this.f325671e + Math.abs(f16));
            this.f325675i = (int) this.f325671e;
        } else {
            if (f16 == 0.0f) {
                float f17 = this.f325671e;
                this.f325675i = (int) f17;
                this.f325676j = (int) f17;
            } else {
                this.f325675i = (int) (this.f325671e + Math.abs(f16));
                this.f325676j = (int) this.f325671e;
            }
        }
        float f18 = this.f325674h;
        if (f18 > 0.0f) {
            this.f325678l = (int) (this.f325671e + Math.abs(f18));
            this.f325677k = (int) this.f325671e;
        } else {
            if (f18 == 0.0f) {
                float f19 = this.f325671e;
                this.f325677k = (int) f19;
                this.f325678l = (int) f19;
            } else {
                this.f325677k = (int) (this.f325671e + Math.abs(f18));
                this.f325678l = (int) this.f325671e;
            }
        }
        this.f325667a.setPadding(this.f325675i, this.f325677k, this.f325676j, this.f325678l);
    }

    public void c(Context context, AttributeSet attributeSet, int i16) {
        o.g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.K);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f325669c = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.f325670d = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f325671e = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f325672f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f325673g = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.f325674h = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        float f16 = this.f325670d;
        if (f16 < 0.0f) {
            this.f325670d = -f16;
        }
        float f17 = this.f325671e;
        if (f17 < 0.0f) {
            this.f325671e = -f17;
        }
        float f18 = this.f325672f;
        if (f18 < 0.0f) {
            this.f325672f = -f18;
        }
        b();
    }
}
