package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class SliderSeekBar extends View {
    public int A;
    public Rect B;
    public Rect C;
    public boolean D;
    public boolean E;
    public final View.OnTouchListener F;

    /* renamed from: d, reason: collision with root package name */
    public k1 f140136d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f140137e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f140138f;

    /* renamed from: g, reason: collision with root package name */
    public int f140139g;

    /* renamed from: h, reason: collision with root package name */
    public int f140140h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f140141i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f140142m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f140143n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f140144o;

    /* renamed from: p, reason: collision with root package name */
    public int f140145p;

    /* renamed from: q, reason: collision with root package name */
    public int f140146q;

    /* renamed from: r, reason: collision with root package name */
    public float f140147r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f140148s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f140149t;

    /* renamed from: u, reason: collision with root package name */
    public int f140150u;

    /* renamed from: v, reason: collision with root package name */
    public float f140151v;

    /* renamed from: w, reason: collision with root package name */
    public Paint f140152w;

    /* renamed from: x, reason: collision with root package name */
    public Paint f140153x;

    /* renamed from: y, reason: collision with root package name */
    public float f140154y;

    /* renamed from: z, reason: collision with root package name */
    public int f140155z;

    public SliderSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(SliderSeekBar sliderSeekBar, boolean z16, boolean z17) {
        Drawable drawable;
        if (!sliderSeekBar.f140137e || (drawable = sliderSeekBar.f140143n) == null || sliderSeekBar.f140144o == null || drawable.getBounds().width() <= 0 || sliderSeekBar.f140144o.getBounds().width() <= 0) {
            return;
        }
        l1 l1Var = z16 ? (l1) sliderSeekBar.f140143n : (l1) sliderSeekBar.f140144o;
        if (l1Var.f140250a != z17) {
            l1Var.f140250a = z17;
            l1Var.f140253d.invalidate();
        }
        sliderSeekBar.postInvalidate();
    }

    public static boolean b(SliderSeekBar sliderSeekBar, Drawable drawable, float f16, float f17) {
        if (sliderSeekBar.f140137e && drawable != null) {
            int i16 = drawable.getBounds().bottom;
            int i17 = sliderSeekBar.A;
            if (f17 <= i16 + i17 && f17 >= r2.top - i17 && f16 >= r2.left - i17 && f16 <= r2.right + i17) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(boolean z16) {
        return z16 ? ((l1) this.f140143n).f140250a : ((l1) this.f140144o).f140250a;
    }

    public void d() {
        if (this.B == null || this.C == null) {
            return;
        }
        Rect rect = this.B;
        Rect rect2 = new Rect(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect3 = this.C;
        Rect rect4 = new Rect(rect3.left, rect3.top, rect3.right, rect3.bottom);
        this.f140143n.setBounds(rect2);
        this.f140144o.setBounds(rect4);
        this.f140147r = 0.0f;
        postInvalidate();
    }

    public void e() {
        Drawable drawable = this.f140143n;
        int i16 = this.f140155z;
        drawable.setBounds(i16 - this.f140145p, 0, i16, getHeight());
        Drawable drawable2 = this.f140144o;
        int i17 = this.f140155z;
        int i18 = this.f140139g;
        drawable2.setBounds(i17 + i18, 0, i18 + i17 + this.f140145p, getHeight());
    }

    public boolean f(boolean z16, float f16) {
        Drawable drawable;
        float fMax;
        float fMin;
        if (!this.f140137e || (drawable = this.f140143n) == null || this.f140144o == null || drawable.getBounds().width() <= 0 || this.f140144o.getBounds().width() <= 0) {
            return false;
        }
        if (z16) {
            fMin = this.f140144o.getBounds().left - this.f140140h;
            fMax = Math.max(this.f140155z, this.f140144o.getBounds().left - this.f140139g);
        } else {
            fMax = this.f140143n.getBounds().right + this.f140140h;
            fMin = Math.min(getWidth() - this.f140155z, this.f140143n.getBounds().right + this.f140139g);
        }
        float fMax2 = Math.max(fMax, Math.min(f16, fMin));
        boolean z17 = fMax2 == fMax || fMax2 == fMin;
        if (z16) {
            Rect bounds = this.f140143n.getBounds();
            bounds.offsetTo((int) Math.ceil(fMax2 - this.f140145p), 0);
            this.f140143n.setBounds(bounds);
        } else {
            Rect bounds2 = this.f140144o.getBounds();
            bounds2.offsetTo((int) Math.floor(fMax2), 0);
            this.f140144o.setBounds(bounds2);
        }
        postInvalidate();
        return z17;
    }

    public int getLeftSliderBound() {
        return this.f140143n.getBounds().right;
    }

    public int getRightSliderBound() {
        return this.f140144o.getBounds().left;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f140147r > 0.0f) {
            float width = getWidth() * this.f140147r;
            int i16 = this.f140146q;
            canvas.drawRect(width - (i16 * 0.5f), 0.0f, width + (i16 * 0.5f), getHeight(), this.f140148s);
        }
        if (this.f140137e) {
            int iCenterX = this.f140143n.getBounds().centerX();
            int iCenterX2 = this.f140144o.getBounds().centerX();
            if ((c(true) || c(false)) && this.D && this.E) {
                float f16 = this.f140155z;
                float f17 = this.f140154y;
                canvas.drawRect(f16 + f17, f17, (getWidth() - this.f140155z) - this.f140154y, getBottom() - this.f140154y, this.f140153x);
            }
            if (this.f140143n.getBounds().left > 0) {
                canvas.drawRect(0.0f, 0.0f, iCenterX, getHeight(), this.f140152w);
            }
            if (this.f140144o.getBounds().right < getWidth()) {
                canvas.drawRect(iCenterX2, 0.0f, getWidth(), getHeight(), this.f140152w);
            }
            if (this.D) {
                canvas.drawLine(this.f140143n.getBounds().left, this.f140151v, this.f140144o.getBounds().right, this.f140151v, this.f140149t);
                canvas.drawLine(this.f140143n.getBounds().left, getHeight() - this.f140151v, this.f140144o.getBounds().right, getHeight() - this.f140151v, this.f140149t);
            }
            this.f140143n.draw(canvas);
            this.f140144o.draw(canvas);
        }
    }

    public void setBlackMastPaintColor(int i16) {
        this.f140152w.setColor(i16);
    }

    public void setBorderColor(int i16) {
        this.f140149t.setColor(i16);
    }

    public void setCursorColor(int i16) {
        this.f140148s.setColor(i16);
    }

    public void setCursorPos(float f16) {
        if (this.f140137e) {
            this.f140147r = f16;
            invalidate();
        }
    }

    public void setCursorWidth(int i16) {
        this.f140146q = i16;
    }

    public void setEnableHapticAtEdge(boolean z16) {
        this.f140142m = z16;
    }

    public void setEnableOldBorder(boolean z16) {
        this.E = z16;
    }

    public void setMaskColor(int i16) {
        this.f140152w.setColor(i16);
    }

    public void setOnSliderTouchListener(k1 k1Var) {
        this.f140136d = k1Var;
    }

    public SliderSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140137e = false;
        this.f140138f = false;
        this.f140141i = false;
        this.f140142m = false;
        this.f140147r = -1.0f;
        this.f140155z = 0;
        this.D = true;
        this.E = true;
        j1 j1Var = new j1(this);
        this.F = j1Var;
        this.f140145p = is4.a.b(getContext(), 8);
        this.A = is4.a.b(getContext(), 8);
        this.f140143n = new l1(this, is4.a.i(getContext(), R.raw.video_clip_slider_selected), is4.a.i(getContext(), R.raw.video_clip_slider_normal));
        this.f140144o = new l1(this, is4.a.i(getContext(), R.raw.video_clip_slider_selected), is4.a.i(getContext(), R.raw.video_clip_slider_normal));
        this.D = true;
        postInvalidate();
        this.f140146q = is4.a.b(getContext(), 1);
        is4.a.h(getContext(), R.dimen.ad_);
        this.f140147r = -1.0f;
        Paint paint = new Paint();
        this.f140148s = paint;
        paint.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f140148s.setAlpha(102);
        Paint paint2 = new Paint();
        this.f140152w = paint2;
        paint2.setColor(is4.a.d(getContext(), R.color.BW_0));
        this.f140152w.setAlpha(102);
        Paint paint3 = new Paint();
        this.f140149t = paint3;
        paint3.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f140149t.setStyle(Paint.Style.STROKE);
        int iRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f140150u = iRound;
        this.f140149t.setStrokeWidth(iRound);
        this.f140151v = this.f140150u * 0.5f;
        Paint paint4 = new Paint();
        this.f140153x = paint4;
        paint4.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f140153x.setStyle(Paint.Style.STROKE);
        float fRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f140154y = 0.5f * fRound;
        this.f140153x.setStrokeWidth(fRound);
        this.f140153x.setAlpha(178);
        setOnTouchListener(j1Var);
    }
}
