package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class SliderSeekBar extends View {
    public Rect A;
    public Rect B;
    public boolean C;
    public final View.OnTouchListener D;

    /* renamed from: d, reason: collision with root package name */
    public boolean f142923d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f142924e;

    /* renamed from: f, reason: collision with root package name */
    public int f142925f;

    /* renamed from: g, reason: collision with root package name */
    public int f142926g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f142927h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f142928i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f142929m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f142930n;

    /* renamed from: o, reason: collision with root package name */
    public int f142931o;

    /* renamed from: p, reason: collision with root package name */
    public int f142932p;

    /* renamed from: q, reason: collision with root package name */
    public float f142933q;

    /* renamed from: r, reason: collision with root package name */
    public Paint f142934r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f142935s;

    /* renamed from: t, reason: collision with root package name */
    public int f142936t;

    /* renamed from: u, reason: collision with root package name */
    public float f142937u;

    /* renamed from: v, reason: collision with root package name */
    public Paint f142938v;

    /* renamed from: w, reason: collision with root package name */
    public Paint f142939w;

    /* renamed from: x, reason: collision with root package name */
    public float f142940x;

    /* renamed from: y, reason: collision with root package name */
    public int f142941y;

    /* renamed from: z, reason: collision with root package name */
    public int f142942z;

    public SliderSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(SliderSeekBar sliderSeekBar, boolean z16, boolean z17) {
        Drawable drawable;
        if (!sliderSeekBar.f142923d || (drawable = sliderSeekBar.f142929m) == null || sliderSeekBar.f142930n == null || drawable.getBounds().width() <= 0 || sliderSeekBar.f142930n.getBounds().width() <= 0) {
            return;
        }
        e4 e4Var = z16 ? (e4) sliderSeekBar.f142929m : (e4) sliderSeekBar.f142930n;
        if (e4Var.f143015a != z17) {
            e4Var.f143015a = z17;
            e4Var.f143018d.invalidate();
        }
        sliderSeekBar.postInvalidate();
    }

    public static boolean b(SliderSeekBar sliderSeekBar, Drawable drawable, float f16, float f17) {
        if (sliderSeekBar.f142923d && drawable != null) {
            int i16 = drawable.getBounds().bottom;
            int i17 = sliderSeekBar.f142942z;
            if (f17 <= i16 + i17 && f17 >= r2.top - i17 && f16 >= r2.left - i17 && f16 <= r2.right + i17) {
                return true;
            }
        }
        return false;
    }

    public void c() {
        this.f142929m = new e4(this, is4.a.i(getContext(), R.raw.video_clip_slider_selected), is4.a.i(getContext(), R.raw.video_clip_slider_normal));
        this.f142930n = new e4(this, is4.a.i(getContext(), R.raw.video_clip_slider_selected), is4.a.i(getContext(), R.raw.video_clip_slider_normal));
        this.C = true;
        postInvalidate();
    }

    public void d() {
        this.f142931o = is4.a.b(getContext(), 8);
        this.f142942z = is4.a.b(getContext(), 8);
        c();
        this.f142932p = is4.a.b(getContext(), 1);
        is4.a.h(getContext(), R.dimen.a76);
        this.f142933q = -1.0f;
        Paint paint = new Paint();
        this.f142934r = paint;
        paint.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f142934r.setAlpha(102);
        Paint paint2 = new Paint();
        this.f142938v = paint2;
        paint2.setColor(is4.a.d(getContext(), R.color.BW_0));
        this.f142938v.setAlpha(102);
        Paint paint3 = new Paint();
        this.f142935s = paint3;
        paint3.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f142935s.setStyle(Paint.Style.STROKE);
        int iRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f142936t = iRound;
        this.f142935s.setStrokeWidth(iRound);
        this.f142937u = this.f142936t * 0.5f;
        Paint paint4 = new Paint();
        this.f142939w = paint4;
        paint4.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f142939w.setStyle(Paint.Style.STROKE);
        float fRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f142940x = 0.5f * fRound;
        this.f142939w.setStrokeWidth(fRound);
        this.f142939w.setAlpha(178);
        setOnTouchListener(this.D);
    }

    public final boolean e(boolean z16) {
        return z16 ? ((e4) this.f142929m).f143015a : ((e4) this.f142930n).f143015a;
    }

    public boolean f(boolean z16, float f16) {
        Drawable drawable;
        float fMax;
        float fMin;
        if (!this.f142923d || (drawable = this.f142929m) == null || this.f142930n == null || drawable.getBounds().width() <= 0 || this.f142930n.getBounds().width() <= 0) {
            return false;
        }
        if (z16) {
            fMin = this.f142930n.getBounds().left - this.f142926g;
            fMax = Math.max(this.f142941y, this.f142930n.getBounds().left - this.f142925f);
        } else {
            fMax = this.f142929m.getBounds().right + this.f142926g;
            fMin = Math.min(getWidth() - this.f142941y, this.f142929m.getBounds().right + this.f142925f);
        }
        float fMax2 = Math.max(fMax, Math.min(f16, fMin));
        boolean z17 = fMax2 == fMax || fMax2 == fMin;
        if (z16) {
            Rect bounds = this.f142929m.getBounds();
            bounds.offsetTo((int) Math.ceil(fMax2 - this.f142931o), 0);
            this.f142929m.setBounds(bounds);
        } else {
            Rect bounds2 = this.f142930n.getBounds();
            bounds2.offsetTo((int) Math.floor(fMax2), 0);
            this.f142930n.setBounds(bounds2);
        }
        postInvalidate();
        return z17;
    }

    public int getLeftSliderBound() {
        return this.f142929m.getBounds().right;
    }

    public int getRightSliderBound() {
        return this.f142930n.getBounds().left;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f142933q > 0.0f) {
            float width = getWidth() * this.f142933q;
            int i16 = this.f142932p;
            canvas.drawRect(width - (i16 * 0.5f), 0.0f, width + (i16 * 0.5f), getHeight(), this.f142934r);
        }
        if (this.f142923d) {
            int iCenterX = this.f142929m.getBounds().centerX();
            int iCenterX2 = this.f142930n.getBounds().centerX();
            if ((e(true) || e(false)) && this.C) {
                float f16 = this.f142941y;
                float f17 = this.f142940x;
                canvas.drawRect(f16 + f17, f17, (getWidth() - this.f142941y) - this.f142940x, getBottom() - this.f142940x, this.f142939w);
            }
            if (this.f142929m.getBounds().left > 0) {
                canvas.drawRect(0.0f, 0.0f, iCenterX, getHeight(), this.f142938v);
            }
            if (this.f142930n.getBounds().right < getWidth()) {
                canvas.drawRect(iCenterX2, 0.0f, getWidth(), getHeight(), this.f142938v);
            }
            if (this.C) {
                float f18 = iCenterX;
                float f19 = this.f142937u;
                float f26 = iCenterX2;
                canvas.drawLine(f18, f19, f26, f19, this.f142935s);
                canvas.drawLine(f18, getHeight() - this.f142937u, f26, getHeight() - this.f142937u, this.f142935s);
            }
            this.f142929m.draw(canvas);
            this.f142930n.draw(canvas);
        }
    }

    public void setCursorColor(int i16) {
        this.f142934r.setColor(i16);
    }

    public void setCursorPos(float f16) {
        if (this.f142923d) {
            this.f142933q = f16;
            invalidate();
        }
    }

    public void setCursorWidth(int i16) {
        this.f142932p = i16;
    }

    public void setEnableHapticAtEdge(boolean z16) {
        this.f142928i = z16;
    }

    public void setMaskColor(int i16) {
        this.f142938v.setColor(i16);
    }

    public void setOnSliderTouchListener(d4 d4Var) {
    }

    public SliderSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f142923d = false;
        this.f142924e = false;
        this.f142927h = false;
        this.f142928i = false;
        this.f142933q = -1.0f;
        this.f142941y = 0;
        this.C = true;
        this.D = new c4(this);
        d();
    }
}
