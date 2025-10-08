package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class WxaScrollView extends FrameLayout implements s0, t0, w71.u {

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f75926d;

    /* renamed from: e, reason: collision with root package name */
    public ScrollView f75927e;

    /* renamed from: f, reason: collision with root package name */
    public HorizontalScrollView f75928f;

    /* renamed from: g, reason: collision with root package name */
    public r0 f75929g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f75930h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f75931i;

    /* renamed from: m, reason: collision with root package name */
    public float f75932m;

    /* renamed from: n, reason: collision with root package name */
    public float[] f75933n;

    /* renamed from: o, reason: collision with root package name */
    public float f75934o;

    /* renamed from: p, reason: collision with root package name */
    public int f75935p;

    /* renamed from: q, reason: collision with root package name */
    public int f75936q;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f75937r;

    /* renamed from: s, reason: collision with root package name */
    public final GradientDrawable f75938s;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f75939t;

    public WxaScrollView(Context context, boolean z16) {
        super(context);
        this.f75930h = true;
        this.f75931i = true;
        this.f75937r = new Paint();
        this.f75938s = new GradientDrawable();
        this.f75939t = new float[8];
        this.f75930h = z16;
        this.f75931i = true ^ z16;
        c();
    }

    private Drawable getShadowDrawable() {
        int i16;
        int i17 = this.f75936q;
        GradientDrawable gradientDrawable = this.f75938s;
        if (i17 != 0) {
            gradientDrawable.setColor(i17);
        }
        float[] fArr = this.f75933n;
        if (fArr != null && fArr.length > 3) {
            float f16 = fArr[0];
            float[] fArr2 = this.f75939t;
            fArr2[0] = f16;
            fArr2[1] = fArr[0];
            float f17 = fArr[1];
            fArr2[2] = f17;
            fArr2[3] = f17;
            float f18 = fArr[3];
            fArr2[4] = f18;
            fArr2[5] = f18;
            float f19 = fArr[2];
            fArr2[6] = f19;
            fArr2[7] = f19;
            gradientDrawable.setCornerRadii(fArr2);
        }
        float f26 = this.f75934o;
        if (f26 > 0.0f && (i16 = this.f75935p) != 0) {
            gradientDrawable.setStroke((int) f26, i16);
        }
        return gradientDrawable;
    }

    public final void a() {
        if (this.f75930h) {
            this.f75928f.removeView(this.f75926d);
            super.removeView(this.f75928f);
            this.f75927e.removeView(this.f75926d);
            super.removeView(this.f75927e);
            super.addView(this.f75927e, 0, new ViewGroup.LayoutParams(-1, -1));
            this.f75927e.addView(this.f75926d, 0, new ViewGroup.LayoutParams(-1, -2));
            return;
        }
        this.f75927e.removeView(this.f75926d);
        super.removeView(this.f75927e);
        this.f75928f.removeView(this.f75926d);
        super.removeView(this.f75928f);
        super.addView(this.f75928f, 0, new ViewGroup.LayoutParams(-1, -1));
        this.f75928f.addView(this.f75926d, 0, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        this.f75926d.addView(view, i16);
    }

    public void b() {
        m2.j("MicroMsg.WxaScrollView", "adjustScrollViewDirection scrollVertical:%b, scrollHorizontal:%b", Boolean.valueOf(this.f75930h), Boolean.valueOf(this.f75931i));
        if (this.f75930h && this.f75927e.getChildCount() == 0) {
            a();
        } else if (this.f75931i && this.f75928f.getChildCount() == 0) {
            a();
        }
    }

    public final void c() {
        this.f75927e = new u0(this, getContext());
        this.f75928f = new v0(this, getContext());
        this.f75926d = new FrameLayout(getContext());
        a();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f75937r;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            float f16 = this.f75932m;
            boolean z16 = true;
            if (f16 > 0.0f) {
                double dPow = Math.pow(f16, 2.0d);
                float width = getWidth();
                float height = getHeight();
                float f17 = this.f75932m;
                if (x16 >= f17 ? !(x16 <= width - f17 || (y16 >= f17 ? y16 <= height - f17 || Math.pow((x16 + f17) - width, 2.0d) + Math.pow((y16 + this.f75932m) - height, 2.0d) <= dPow : Math.pow((x16 + f17) - width, 2.0d) + Math.pow(this.f75932m - y16, 2.0d) <= dPow)) : !(y16 >= f17 ? y16 <= height - f17 || Math.pow(f17 - x16, 2.0d) + Math.pow((y16 + this.f75932m) - height, 2.0d) <= dPow : Math.pow(f17 - x16, 2.0d) + Math.pow(this.f75932m - y16, 2.0d) <= dPow)) {
                    z16 = false;
                }
            }
            if (!z16) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float[] fArr = this.f75933n;
        if (fArr != null && fArr.length == 4) {
            super.draw(canvas);
            return;
        }
        float f16 = 0.0f;
        boolean z16 = true;
        boolean z17 = this.f75932m > 0.0f;
        if (z17) {
            canvas.save();
            Path path = new Path();
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            float f17 = this.f75932m;
            path.addRoundRect(rectF, f17, f17, Path.Direction.CW);
            canvas.clipPath(path);
        }
        int i16 = this.f75936q;
        if (i16 != 0) {
            canvas.drawColor(i16);
        }
        float f18 = this.f75934o;
        if (f18 > 0.0f) {
            float f19 = f18 / 2.0f;
            RectF rectF2 = new RectF(f19, f19, getWidth() - f19, getHeight() - f19);
            float f26 = this.f75932m;
            canvas.drawRoundRect(rectF2, f26, f26, this.f75937r);
            if (z17) {
                canvas.restore();
            }
            canvas.save();
            Path path2 = new Path();
            float f27 = this.f75932m;
            if (f27 > 0.0f) {
                float f28 = this.f75934o;
                if (f27 - f28 > 0.0f) {
                    f16 = f27 - f28;
                }
            }
            float f29 = this.f75934o;
            path2.addRoundRect(new RectF(f29, f29, getWidth() - this.f75934o, getHeight() - this.f75934o), f16, f16, Path.Direction.CW);
            canvas.clipPath(path2);
        } else {
            z16 = z17;
        }
        int iSave = canvas.save();
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        if (z16) {
            canvas.restore();
        }
    }

    public ViewGroup getTargetView() {
        return this.f75926d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.coverview.s0
    public int getTargetViewChildCount() {
        return this.f75926d.getChildCount();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        this.f75926d.removeView(view);
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
        if (this.f75930h) {
            this.f75927e.scrollTo(i16, i17);
        } else {
            this.f75928f.scrollTo(i16, i17);
        }
        invalidate();
    }

    @Override // w71.u
    public void setBgColor(int i16) {
        this.f75936q = i16;
    }

    @Override // w71.u
    public void setBorderColor(int i16) {
        this.f75935p = i16;
        this.f75937r.setColor(i16);
    }

    @Override // w71.u
    public void setBorderRadius(float f16) {
        this.f75932m = f16;
    }

    @Override // w71.u
    public void setBorderWidth(float f16) {
        this.f75934o = f16;
        this.f75937r.setStrokeWidth(f16);
    }

    public void setOnScrollChangedListener(r0 r0Var) {
        this.f75929g = r0Var;
    }

    public void setScrollHorizontal(boolean z16) {
        this.f75931i = z16;
    }

    public void setScrollVertical(boolean z16) {
        this.f75930h = z16;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        this.f75926d.addView(view, i16, layoutParams);
    }

    @Override // w71.u
    public void setBorderRadius(float[] fArr) {
        this.f75933n = fArr;
        if (fArr == null || fArr.length <= 0) {
            return;
        }
        setBackground(getShadowDrawable());
    }

    public WxaScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f75930h = true;
        this.f75931i = true;
        this.f75937r = new Paint();
        this.f75938s = new GradientDrawable();
        this.f75939t = new float[8];
        c();
    }

    public WxaScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f75930h = true;
        this.f75931i = true;
        this.f75937r = new Paint();
        this.f75938s = new GradientDrawable();
        this.f75939t = new float[8];
        c();
    }
}
