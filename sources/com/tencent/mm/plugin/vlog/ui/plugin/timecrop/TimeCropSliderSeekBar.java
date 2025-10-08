package com.tencent.mm.plugin.vlog.ui.plugin.timecrop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;
import is4.a;
import xb4.b;
import xb4.c;
import xb4.d;

/* loaded from: classes13.dex */
public class TimeCropSliderSeekBar extends View {
    public int A;
    public Paint B;
    public float C;
    public int D;
    public int E;
    public Rect F;
    public Rect G;
    public final boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final View.OnTouchListener f165855J;

    /* renamed from: d, reason: collision with root package name */
    public c f165856d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f165857e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f165858f;

    /* renamed from: g, reason: collision with root package name */
    public int f165859g;

    /* renamed from: h, reason: collision with root package name */
    public int f165860h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f165861i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f165862m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f165863n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f165864o;

    /* renamed from: p, reason: collision with root package name */
    public int f165865p;

    /* renamed from: q, reason: collision with root package name */
    public float f165866q;

    /* renamed from: r, reason: collision with root package name */
    public int f165867r;

    /* renamed from: s, reason: collision with root package name */
    public float f165868s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f165869t;

    /* renamed from: u, reason: collision with root package name */
    public Paint f165870u;

    /* renamed from: v, reason: collision with root package name */
    public int f165871v;

    /* renamed from: w, reason: collision with root package name */
    public float f165872w;

    /* renamed from: x, reason: collision with root package name */
    public Paint f165873x;

    /* renamed from: y, reason: collision with root package name */
    public Paint f165874y;

    /* renamed from: z, reason: collision with root package name */
    public int f165875z;

    public TimeCropSliderSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(TimeCropSliderSeekBar timeCropSliderSeekBar, boolean z16, boolean z17) {
        Drawable drawable;
        if (!timeCropSliderSeekBar.f165857e || (drawable = timeCropSliderSeekBar.f165863n) == null || timeCropSliderSeekBar.f165864o == null || drawable.getBounds().width() <= 0 || timeCropSliderSeekBar.f165864o.getBounds().width() <= 0) {
            return;
        }
        d dVar = z16 ? (d) timeCropSliderSeekBar.f165863n : (d) timeCropSliderSeekBar.f165864o;
        if (dVar.f422233a != z17) {
            dVar.f422233a = z17;
            dVar.f422236d.invalidate();
        }
        timeCropSliderSeekBar.postInvalidate();
    }

    public static boolean b(TimeCropSliderSeekBar timeCropSliderSeekBar, Drawable drawable, float f16, float f17) {
        if (timeCropSliderSeekBar.f165857e && drawable != null) {
            int i16 = drawable.getBounds().bottom;
            int i17 = timeCropSliderSeekBar.E;
            if (f17 <= i16 + i17 && f17 >= r2.top - i17 && f16 >= r2.left - i17 && f16 <= r2.right + i17) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(boolean z16) {
        return z16 ? ((d) this.f165863n).f422233a : ((d) this.f165864o).f422233a;
    }

    public void d() {
        this.f165863n = new d(this, a.i(getContext(), R.drawable.icon_filled_clip_border), a.i(getContext(), R.drawable.icon_filled_clip_border));
        this.f165864o = new d(this, a.i(getContext(), R.drawable.icon_filled_clip_border), a.i(getContext(), R.drawable.icon_filled_clip_border));
        this.I = false;
        int iB = a.b(getContext(), 16);
        this.f165865p = iB;
        this.f165866q = iB * 0.5f;
        this.E = a.b(getContext(), 8);
        e();
        postInvalidate();
    }

    public final void e() {
        Drawable drawable = this.f165863n;
        int i16 = this.D;
        int i17 = this.f165865p;
        drawable.setBounds(i16 - (i17 / 2), 0, i16 + (i17 / 2), getHeight());
        Drawable drawable2 = this.f165864o;
        int i18 = this.D;
        int i19 = this.f165859g;
        int i26 = this.f165865p;
        drawable2.setBounds((i18 + i19) - (i26 / 2), 0, i19 + i18 + (i26 / 2), getHeight());
    }

    public boolean f(boolean z16, float f16) {
        Drawable drawable;
        float fMax;
        float fMin;
        if (!this.f165857e || (drawable = this.f165863n) == null || this.f165864o == null || drawable.getBounds().width() <= 0 || this.f165864o.getBounds().width() <= 0) {
            return false;
        }
        if (z16) {
            fMin = (this.f165864o.getBounds().right - this.f165860h) + this.f165866q;
            fMax = Math.max(this.D, (this.f165864o.getBounds().right - this.f165859g) - this.f165866q);
        } else {
            fMax = (this.f165863n.getBounds().left + this.f165860h) - this.f165866q;
            fMin = Math.min(getWidth() - this.D, this.f165863n.getBounds().left + this.f165859g + this.f165866q);
        }
        float fMax2 = Math.max(fMax, Math.min(f16, fMin));
        boolean z17 = fMax2 == fMax || fMax2 == fMin;
        if (z16) {
            Rect bounds = this.f165863n.getBounds();
            bounds.offsetTo((int) Math.ceil(fMax2 - this.f165866q), 0);
            this.f165863n.setBounds(bounds);
        } else {
            Rect bounds2 = this.f165864o.getBounds();
            bounds2.offsetTo((int) Math.floor(fMax2 - this.f165866q), 0);
            this.f165864o.setBounds(bounds2);
        }
        postInvalidate();
        return z17;
    }

    public int getLeftSliderBound() {
        return (int) (this.f165863n.getBounds().left + this.f165866q);
    }

    public int getRightSliderBound() {
        return (int) (this.f165864o.getBounds().right - this.f165866q);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f165868s > 0.0f) {
            float width = getWidth() * this.f165868s;
            int i16 = this.f165867r;
            canvas.drawRect(width - (i16 * 0.5f), this.f165875z, width + (i16 * 0.5f), r2 + (this.I ? getHeight() : this.A), this.f165869t);
        }
        if (this.f165857e) {
            int iCenterX = this.f165863n.getBounds().centerX();
            int iCenterX2 = this.f165864o.getBounds().centerX();
            if ((c(true) || c(false)) && this.I) {
                float f16 = this.D;
                float f17 = this.C;
                canvas.drawRect(f16 + f17, f17, (getWidth() - this.D) - this.C, getBottom() - this.C, this.B);
            }
            if (this.f165863n.getBounds().left > 0) {
                canvas.drawRect(0.0f, 0.0f, iCenterX, getHeight(), this.f165873x);
            }
            if (this.f165864o.getBounds().right < getWidth()) {
                canvas.drawRect(iCenterX2, 0.0f, getWidth(), getHeight(), this.f165873x);
            }
            if (this.H && this.A != 0) {
                canvas.drawRect(iCenterX, this.f165875z - getTop(), iCenterX2, (this.f165875z + this.A) - getTop(), this.f165874y);
            }
            if (this.I) {
                float f18 = iCenterX;
                float f19 = this.f165872w;
                float f26 = iCenterX2;
                canvas.drawLine(f18, f19, f26, f19, this.f165870u);
                canvas.drawLine(f18, getHeight() - this.f165872w, f26, getHeight() - this.f165872w, this.f165870u);
            }
            this.f165863n.draw(canvas);
            this.f165864o.draw(canvas);
        }
    }

    public void setContentHeight(int i16) {
        this.A = i16;
    }

    public void setContentTop(int i16) {
        this.f165875z = i16;
    }

    public void setCursorPos(float f16) {
        if (this.f165857e) {
            this.f165868s = f16;
            invalidate();
        }
    }

    public void setEnableHapticAtEdge(boolean z16) {
        this.f165862m = z16;
    }

    public void setMaskColor(int i16) {
        this.f165873x.setColor(i16);
    }

    public void setOnSliderTouchListener(c cVar) {
        this.f165856d = cVar;
    }

    public TimeCropSliderSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f165857e = false;
        this.f165858f = false;
        this.f165861i = false;
        this.f165862m = false;
        this.f165868s = -1.0f;
        this.f165875z = 0;
        this.A = 0;
        this.D = 0;
        this.H = true;
        this.I = true;
        b bVar = new b(this);
        this.f165855J = bVar;
        int iB = a.b(getContext(), 8);
        this.f165865p = iB;
        this.f165866q = iB * 0.5f;
        this.E = a.b(getContext(), 16);
        this.f165863n = new d(this, a.i(getContext(), R.raw.video_clip_slider_selected), a.i(getContext(), R.raw.video_clip_slider_normal));
        this.f165864o = new d(this, a.i(getContext(), R.raw.video_clip_slider_selected), a.i(getContext(), R.raw.video_clip_slider_normal));
        this.I = true;
        postInvalidate();
        this.f165867r = a.b(getContext(), 2);
        a.h(getContext(), R.dimen.ad_);
        this.f165868s = -1.0f;
        Paint paint = new Paint();
        this.f165869t = paint;
        paint.setColor(a.d(getContext(), R.color.f35393an));
        this.f165869t.setAlpha(102);
        Paint paint2 = new Paint();
        this.f165873x = paint2;
        paint2.setColor(a.d(getContext(), R.color.f35550f3));
        this.f165873x.setAlpha(102);
        Paint paint3 = new Paint();
        this.f165874y = paint3;
        paint3.setColor(a.d(getContext(), R.color.f35367a7));
        this.f165874y.setAlpha(102);
        Paint paint4 = new Paint();
        this.f165870u = paint4;
        paint4.setColor(a.d(getContext(), R.color.aaw));
        this.f165870u.setStyle(Paint.Style.STROKE);
        int iRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f165871v = iRound;
        this.f165870u.setStrokeWidth(iRound);
        this.f165872w = this.f165871v * 0.5f;
        Paint paint5 = new Paint();
        this.B = paint5;
        paint5.setColor(a.d(getContext(), R.color.aaw));
        this.B.setStyle(Paint.Style.STROKE);
        float fRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.C = 0.5f * fRound;
        this.B.setStrokeWidth(fRound);
        this.B.setAlpha(178);
        setOnTouchListener(bVar);
    }
}
