package com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import bg.m;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.sdk.platformtools.a3;
import cp0.l4;
import cp0.m4;
import cp0.n4;
import cp0.o4;
import cp0.o6;
import cp0.p4;
import cp0.q4;
import cp0.q6;
import cp0.r4;
import cp0.r5;
import cp0.s4;
import cp0.s5;
import cp0.t4;
import cp0.t5;
import cp0.u4;
import cp0.v4;
import cp0.w4;
import cp0.x4;
import d05.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pq0.a0;
import pq0.f;
import pq0.r;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\bB'\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\u000e\u00a2\u0006\u0004\b8\u00109J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001b\u0010\u001c\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012R\u001b\u0010 \u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0010\u001a\u0004\b\"\u0010\u001fR\u001b\u0010&\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0010\u001a\u0004\b%\u0010\u001fR\u001b\u0010)\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b(\u0010\u0012R\u001b\u0010,\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u0010\u001a\u0004\b+\u0010\u0012R\u001b\u0010/\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u0010\u001a\u0004\b.\u0010\u0012R\u001b\u00102\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0010\u001a\u0004\b1\u0010\u0012\u00a8\u0006:"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipStorylineCursor;", "Landroid/view/View;", "", "getCurrentCursorOffset", "", "newCursorOffset", "Loh5/f0;", "setCursorOffset", "Lcp0/m4;", "timelineViewScrollListener", "setTimelineViewScrollListener", "Lcp0/l4;", "cursorMoveListener", "setCursorMoveListener", "", "e", "Loh5/g;", "getHorizontalInset", "()I", "horizontalInset", "f", "getTopInset", "topInset", "g", "getItemHeight", "itemHeight", "h", "getScreenWidth", "screenWidth", "i", "getBorderStokeWidth", "()F", "borderStokeWidth", "m", "getCursorWidth", "cursorWidth", "n", "getBorderStokeCornerRadius", "borderStokeCornerRadius", "o", "getBaseColor", "baseColor", "p", "getMaskColor", "maskColor", "q", "getBorderVerticalMargin", "borderVerticalMargin", "w", "getCursorTouchWidth", "cursorTouchWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ClipStorylineCursor extends View {
    public m4 A;
    public float B;
    public float C;
    public float D;
    public boolean E;

    /* renamed from: d, reason: collision with root package name */
    public l4 f65179d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g horizontalInset;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g topInset;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g itemHeight;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g screenWidth;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g borderStokeWidth;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g cursorWidth;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g borderStokeCornerRadius;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g baseColor;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g maskColor;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final g borderVerticalMargin;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f65190r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f65191s;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f65192t;

    /* renamed from: u, reason: collision with root package name */
    public float f65193u;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f65194v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final g cursorTouchWidth;

    /* renamed from: x, reason: collision with root package name */
    public final RectF f65196x;

    /* renamed from: y, reason: collision with root package name */
    public final RectF f65197y;

    /* renamed from: z, reason: collision with root package name */
    public final RectF f65198z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClipStorylineCursor(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final int getBaseColor() {
        return ((Number) ((n) this.baseColor).getValue()).intValue();
    }

    private final float getBorderStokeCornerRadius() {
        return ((Number) ((n) this.borderStokeCornerRadius).getValue()).floatValue();
    }

    private final float getBorderStokeWidth() {
        return ((Number) ((n) this.borderStokeWidth).getValue()).floatValue();
    }

    private final int getBorderVerticalMargin() {
        return ((Number) ((n) this.borderVerticalMargin).getValue()).intValue();
    }

    private final int getCursorTouchWidth() {
        return ((Number) ((n) this.cursorTouchWidth).getValue()).intValue();
    }

    private final float getCursorWidth() {
        return ((Number) ((n) this.cursorWidth).getValue()).floatValue();
    }

    private final int getHorizontalInset() {
        return ((Number) ((n) this.horizontalInset).getValue()).intValue();
    }

    private final int getItemHeight() {
        return ((Number) ((n) this.itemHeight).getValue()).intValue();
    }

    private final int getMaskColor() {
        return ((Number) ((n) this.maskColor).getValue()).intValue();
    }

    private final int getScreenWidth() {
        return ((Number) ((n) this.screenWidth).getValue()).intValue();
    }

    private final int getTopInset() {
        return ((Number) ((n) this.topInset).getValue()).intValue();
    }

    public final void a() {
        this.f65193u = getHorizontalInset();
        invalidate();
    }

    public final double getCurrentCursorOffset() {
        return this.f65193u - getHorizontalInset();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        MJTime duration;
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        this.f65194v.set(this.f65193u - getCursorTouchWidth(), getTop(), this.f65193u + getCursorTouchWidth(), getBottom());
        RectF rectF = this.f65196x;
        rectF.set(getLeft() + getHorizontalInset(), getTop() + getTopInset(), getRight() - getHorizontalInset(), getTop() + getTopInset() + getItemHeight());
        m4 m4Var = this.A;
        if (m4Var != null) {
            q6 q6Var = ((o6) m4Var).f204960a;
            float currentScrolledX = (float) q6Var.n4().getCurrentScrolledX();
            a0 a0VarO4 = q6Var.o4();
            double dS = -1.0d;
            if (a0VarO4 != null) {
                r rVarN = a0VarO4.n();
                MJTimeRange mJTimeRangeT0 = null;
                f fVar = rVarN instanceof f ? (f) rVarN : null;
                if (fVar != null) {
                    if (fVar.f329849c != m.ImageClip) {
                        Segment segment = fVar.f329847a;
                        ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                        if (clipSegment != null) {
                            mJTimeRangeT0 = MJTimeRange.InvalidTimeRange;
                            Timeline timelineD = clipSegment.D();
                            if (timelineD != null) {
                                mJTimeRangeT0 = ClipSegment.T0(clipSegment, timelineD);
                            }
                        }
                        if (mJTimeRangeT0 != null && (duration = mJTimeRangeT0.getDuration()) != null) {
                            dS = duration.toSeconds();
                        }
                        dS *= a0VarO4.s(q6Var.n4().getTimelineLayoutType());
                    }
                }
            }
            if (dS > 0.0d) {
                RectF rectF2 = this.f65197y;
                rectF2.set(getHorizontalInset() - currentScrolledX, getTop() + getTopInset(), getHorizontalInset(), getTop() + getTopInset() + getItemHeight());
                RectF rectF3 = this.f65198z;
                rectF3.set(getRight() - getHorizontalInset(), getTop() + getTopInset(), (float) ((getHorizontalInset() + dS) - currentScrolledX), getTop() + getTopInset() + getItemHeight());
                Paint paint = this.f65190r;
                canvas.drawRect(rectF2, paint);
                canvas.drawRect(rectF3, paint);
            }
        }
        float borderVerticalMargin = rectF.top - getBorderVerticalMargin();
        float borderVerticalMargin2 = rectF.bottom + getBorderVerticalMargin();
        canvas.drawRoundRect(rectF, getBorderStokeCornerRadius(), getBorderStokeCornerRadius(), this.f65191s);
        float f16 = this.f65193u;
        canvas.drawLine(f16, borderVerticalMargin, f16, borderVerticalMargin2, this.f65192t);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        l4 l4Var;
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = motionEvent.getX();
            this.C = motionEvent.getY();
            this.D = motionEvent.getX();
            motionEvent.getY();
            boolean zContains = this.f65194v.contains(this.B, this.C);
            this.E = zContains;
            if (zContains && (l4Var = this.f65179d) != null) {
                q6 q6Var = ((t5) l4Var).f205047a;
                e.launchUI$default(q6Var, null, null, new s5(q6Var, null), 3, null);
            }
        } else {
            if (actionMasked == 1) {
                this.E = false;
                l4 l4Var2 = this.f65179d;
                if (l4Var2 != null) {
                    ((t5) l4Var2).a();
                }
                return true;
            }
            if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.E = false;
                    l4 l4Var3 = this.f65179d;
                    if (l4Var3 != null) {
                        ((t5) l4Var3).a();
                    }
                    return true;
                }
            } else if (this.E) {
                float x16 = motionEvent.getX() - this.D;
                motionEvent.getY();
                this.D = motionEvent.getX();
                motionEvent.getY();
                float f16 = this.f65193u + x16;
                float horizontalInset = getHorizontalInset();
                if (f16 < horizontalInset) {
                    f16 = horizontalInset;
                }
                float screenWidth = getScreenWidth() - getHorizontalInset();
                if (f16 > screenWidth) {
                    f16 = screenWidth;
                }
                this.f65193u = f16;
                l4 l4Var4 = this.f65179d;
                if (l4Var4 != null) {
                    float horizontalInset2 = f16 - getHorizontalInset();
                    t5 t5Var = (t5) l4Var4;
                    a0 a0VarO4 = t5Var.f205047a.o4();
                    if (a0VarO4 != null) {
                        q6 q6Var2 = t5Var.f205047a;
                        e.launchUI$default(q6Var2, null, null, new r5(q6Var2, horizontalInset2, a0VarO4, null), 3, null);
                    }
                }
                invalidate();
            }
        }
        return this.E;
    }

    public final void setCursorMoveListener(l4 cursorMoveListener) {
        o.g(cursorMoveListener, "cursorMoveListener");
        this.f65179d = cursorMoveListener;
    }

    public final void setCursorOffset(float f16) {
        float horizontalInset = getHorizontalInset() + f16;
        float horizontalInset2 = getHorizontalInset();
        if (horizontalInset < horizontalInset2) {
            horizontalInset = horizontalInset2;
        }
        float screenWidth = getScreenWidth() - getHorizontalInset();
        if (horizontalInset > screenWidth) {
            horizontalInset = screenWidth;
        }
        this.f65193u = horizontalInset;
        invalidate();
    }

    public final void setTimelineViewScrollListener(m4 timelineViewScrollListener) {
        o.g(timelineViewScrollListener, "timelineViewScrollListener");
        this.A = timelineViewScrollListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipStorylineCursor(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.horizontalInset = h.a(new t4(context));
        this.topInset = h.a(new x4(context));
        this.itemHeight = h.a(new u4(context));
        this.screenWidth = h.a(new w4(context));
        this.borderStokeWidth = h.a(new p4(context));
        this.cursorWidth = h.a(new s4(context));
        this.borderStokeCornerRadius = h.a(new o4(context));
        this.baseColor = h.a(new n4(context));
        this.maskColor = h.a(new v4(context));
        this.borderVerticalMargin = h.a(new q4(context));
        Paint paint = new Paint();
        paint.setColor(getMaskColor());
        paint.setAntiAlias(true);
        this.f65190r = paint;
        Paint paint2 = new Paint();
        paint2.setColor(getBaseColor());
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(getBorderStokeWidth());
        this.f65191s = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(getBaseColor());
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(getBorderStokeWidth());
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.f65192t = paint3;
        this.f65193u = (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 72);
        this.f65194v = new RectF();
        this.cursorTouchWidth = h.a(new r4(context));
        this.f65196x = new RectF();
        this.f65197y = new RectF();
        this.f65198z = new RectF();
    }
}
