package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class EditSliderSeekBar extends View {
    public Rect A;
    public Rect B;
    public boolean C;
    public final View.OnTouchListener D;

    /* renamed from: d, reason: collision with root package name */
    public b f140033d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f140034e;

    /* renamed from: f, reason: collision with root package name */
    public int f140035f;

    /* renamed from: g, reason: collision with root package name */
    public int f140036g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f140037h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f140038i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f140039m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f140040n;

    /* renamed from: o, reason: collision with root package name */
    public int f140041o;

    /* renamed from: p, reason: collision with root package name */
    public int f140042p;

    /* renamed from: q, reason: collision with root package name */
    public float f140043q;

    /* renamed from: r, reason: collision with root package name */
    public Paint f140044r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f140045s;

    /* renamed from: t, reason: collision with root package name */
    public int f140046t;

    /* renamed from: u, reason: collision with root package name */
    public float f140047u;

    /* renamed from: v, reason: collision with root package name */
    public Paint f140048v;

    /* renamed from: w, reason: collision with root package name */
    public Paint f140049w;

    /* renamed from: x, reason: collision with root package name */
    public float f140050x;

    /* renamed from: y, reason: collision with root package name */
    public int f140051y;

    /* renamed from: z, reason: collision with root package name */
    public int f140052z;

    public EditSliderSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean a(EditSliderSeekBar editSliderSeekBar, Drawable drawable, float f16, float f17) {
        if (editSliderSeekBar.f140034e && drawable != null) {
            int i16 = drawable.getBounds().bottom;
            int i17 = editSliderSeekBar.f140052z;
            if (f17 <= i16 + i17 && f17 >= r2.top - i17 && f16 >= r2.left - i17 && f16 <= r2.right + i17) {
                return true;
            }
        }
        return false;
    }

    public static void b(EditSliderSeekBar editSliderSeekBar, boolean z16) {
        ViewParent parent;
        ViewParent parent2 = editSliderSeekBar.getParent();
        if (parent2 == null || (parent = parent2.getParent()) == null) {
            return;
        }
        parent.requestDisallowInterceptTouchEvent(z16);
    }

    public static void c(EditSliderSeekBar editSliderSeekBar, boolean z16, boolean z17) {
        Drawable drawable;
        if (!editSliderSeekBar.f140034e || (drawable = editSliderSeekBar.f140039m) == null || editSliderSeekBar.f140040n == null || drawable.getBounds().width() <= 0 || editSliderSeekBar.f140040n.getBounds().width() <= 0) {
            return;
        }
        c cVar = z16 ? (c) editSliderSeekBar.f140039m : (c) editSliderSeekBar.f140040n;
        if (cVar.f140187a != z17) {
            cVar.f140187a = z17;
            cVar.f140190d.invalidate();
        }
        editSliderSeekBar.postInvalidate();
    }

    public void d(int i16, int i17, int i18) {
        int i19 = this.f140041o;
        if (i16 <= i19 * 2) {
            throw new IllegalStateException("MaxExtent can not less than sliderWidth * 2");
        }
        this.f140034e = true;
        this.f140051y = i18;
        this.f140035f = i16;
        this.f140036g = i17;
        if (this.C) {
            this.f140039m.setBounds(i18 - i19, 0, i18, getHeight());
            Drawable drawable = this.f140040n;
            int i26 = this.f140051y + this.f140035f;
            drawable.setBounds(i26, 0, this.f140041o + i26, getHeight());
        } else {
            this.f140039m.setBounds(i18 - i19, 0, i18, getHeight());
            Drawable drawable2 = this.f140040n;
            int i27 = this.f140051y + this.f140035f;
            drawable2.setBounds(i27, 0, this.f140041o + i27, getHeight());
        }
        if (this.A == null && this.B == null) {
            this.A = new Rect(this.f140039m.getBounds().left, this.f140039m.getBounds().top, this.f140039m.getBounds().right, this.f140039m.getBounds().bottom);
            this.B = new Rect(this.f140040n.getBounds().left, this.f140040n.getBounds().top, this.f140040n.getBounds().right, this.f140040n.getBounds().bottom);
        }
        invalidate();
    }

    public final boolean e(boolean z16) {
        return z16 ? ((c) this.f140039m).f140187a : ((c) this.f140040n).f140187a;
    }

    public boolean f(boolean z16, float f16) {
        Drawable drawable;
        float fMax;
        float fMin;
        if (!this.f140034e || (drawable = this.f140039m) == null || this.f140040n == null || drawable.getBounds().width() <= 0 || this.f140040n.getBounds().width() <= 0) {
            return false;
        }
        if (z16) {
            fMin = this.f140040n.getBounds().left - this.f140036g;
            fMax = Math.max(this.f140051y, this.f140040n.getBounds().left - this.f140035f);
        } else {
            fMax = this.f140039m.getBounds().right + this.f140036g;
            fMin = Math.min(this.f140051y + this.f140035f, this.f140039m.getBounds().right + this.f140035f);
        }
        float fMax2 = Math.max(fMax, Math.min(f16, fMin));
        boolean z17 = fMax2 == fMax || fMax2 == fMin;
        if (z16) {
            Rect bounds = this.f140039m.getBounds();
            bounds.offsetTo((int) Math.ceil(fMax2 - this.f140041o), 0);
            this.f140039m.setBounds(bounds);
        } else {
            Rect bounds2 = this.f140040n.getBounds();
            bounds2.offsetTo((int) Math.floor(fMax2), 0);
            this.f140040n.setBounds(bounds2);
        }
        postInvalidate();
        return z17;
    }

    public int getLeftSliderBound() {
        return this.f140039m.getBounds().right - this.f140051y;
    }

    public int getRightSliderBound() {
        return this.f140040n.getBounds().left - this.f140051y;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f140043q > 0.0f) {
            float width = getWidth() * this.f140043q;
            int i16 = this.f140042p;
            canvas.drawRect(width - (i16 * 0.5f), 0.0f, width + (i16 * 0.5f), getHeight(), this.f140044r);
        }
        if (this.f140034e) {
            int iCenterX = this.f140039m.getBounds().centerX();
            int iCenterX2 = this.f140040n.getBounds().centerX();
            if ((e(true) || e(false)) && this.C) {
                float f16 = this.f140051y;
                float f17 = this.f140050x;
                canvas.drawRect(f16 + f17, f17, (getWidth() - this.f140051y) - this.f140050x, getBottom() - this.f140050x, this.f140049w);
            }
            if (this.f140039m.getBounds().left > 0) {
                canvas.drawRect(this.f140051y, 0.0f, iCenterX, getHeight(), this.f140048v);
            }
            if (this.f140040n.getBounds().right < getWidth()) {
                canvas.drawRect(iCenterX2, 0.0f, getWidth() - this.f140051y, getHeight(), this.f140048v);
            }
            if (this.C) {
                float f18 = iCenterX;
                float f19 = this.f140047u;
                float f26 = iCenterX2;
                canvas.drawLine(f18, f19, f26, f19, this.f140045s);
                canvas.drawLine(f18, getHeight() - this.f140047u, f26, getHeight() - this.f140047u, this.f140045s);
            }
            this.f140039m.draw(canvas);
            this.f140040n.draw(canvas);
        }
    }

    public void setCursorPos(float f16) {
        if (this.f140034e) {
            this.f140043q = f16;
            invalidate();
        }
    }

    public void setEnableHapticAtEdge(boolean z16) {
        this.f140038i = z16;
    }

    public void setMaskColor(int i16) {
        this.f140048v.setColor(i16);
    }

    public void setOnSliderTouchListener(b bVar) {
        this.f140033d = bVar;
    }

    public EditSliderSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140034e = false;
        this.f140037h = false;
        this.f140038i = false;
        this.f140043q = -1.0f;
        this.f140051y = 0;
        this.C = true;
        a aVar = new a(this);
        this.D = aVar;
        this.f140041o = is4.a.b(getContext(), 8);
        this.f140052z = is4.a.b(getContext(), 8);
        this.f140039m = new c(this, is4.a.i(getContext(), R.raw.video_clip_slider_selected), is4.a.i(getContext(), R.raw.video_clip_slider_normal));
        this.f140040n = new c(this, is4.a.i(getContext(), R.raw.video_clip_slider_selected), is4.a.i(getContext(), R.raw.video_clip_slider_normal));
        this.C = true;
        postInvalidate();
        this.f140042p = is4.a.b(getContext(), 1);
        is4.a.h(getContext(), R.dimen.ad_);
        this.f140043q = -1.0f;
        Paint paint = new Paint();
        this.f140044r = paint;
        paint.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f140044r.setAlpha(102);
        Paint paint2 = new Paint();
        this.f140048v = paint2;
        paint2.setColor(is4.a.d(getContext(), R.color.BW_0));
        this.f140048v.setAlpha(102);
        Paint paint3 = new Paint();
        this.f140045s = paint3;
        paint3.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f140045s.setStyle(Paint.Style.STROKE);
        int iRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f140046t = iRound;
        this.f140045s.setStrokeWidth(iRound);
        this.f140047u = this.f140046t * 0.5f;
        Paint paint4 = new Paint();
        this.f140049w = paint4;
        paint4.setColor(is4.a.d(getContext(), R.color.BW_BG_100));
        this.f140049w.setStyle(Paint.Style.STROKE);
        float fRound = Math.round(TypedValue.applyDimension(1, 1.5f, getContext().getResources().getDisplayMetrics()));
        this.f140050x = 0.5f * fRound;
        this.f140049w.setStrokeWidth(fRound);
        this.f140049w.setAlpha(178);
        setOnTouchListener(aVar);
    }
}
