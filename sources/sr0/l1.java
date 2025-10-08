package sr0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;

/* loaded from: classes3.dex */
public final class l1 implements tr0.c {

    /* renamed from: a, reason: collision with root package name */
    public MJID f358103a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f358104b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f358105c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f358106d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f358107e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f358108f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f358109g;

    /* renamed from: h, reason: collision with root package name */
    public final Path f358110h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f358111i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f358112j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f358113k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f358114l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f358115m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f358116n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f358117o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f358118p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f358119q;

    public l1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358104b = new RectF();
        this.f358105c = new RectF();
        this.f358106d = new RectF();
        this.f358107e = new RectF();
        this.f358108f = oh5.h.a(new z0(context));
        this.f358109g = oh5.h.a(new a1(context));
        this.f358110h = new Path();
        this.f358111i = oh5.h.a(new h1(context));
        oh5.g gVarA = oh5.h.a(new g1(context));
        oh5.g gVarA2 = oh5.h.a(new e1(context));
        this.f358112j = oh5.h.a(new d1(context));
        this.f358113k = oh5.h.a(new j1(context));
        oh5.g gVarA3 = oh5.h.a(new b1(context));
        oh5.g gVarA4 = oh5.h.a(new f1(context));
        oh5.g gVarA5 = oh5.h.a(new c1(context));
        oh5.g gVarA6 = oh5.h.a(new i1(context));
        oh5.g gVarA7 = oh5.h.a(new k1(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) ((oh5.n) gVarA3).getValue()).intValue());
        paint.setStyle(Paint.Style.FILL);
        this.f358114l = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(((Number) ((oh5.n) gVarA4).getValue()).intValue());
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(((Number) ((oh5.n) gVarA).getValue()).floatValue());
        paint2.setStrokeCap(Paint.Cap.BUTT);
        this.f358115m = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(((Number) ((oh5.n) gVarA5).getValue()).intValue());
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(((Number) ((oh5.n) gVarA2).getValue()).floatValue());
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.f358116n = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setColor(((Number) ((oh5.n) gVarA7).getValue()).intValue());
        paint4.setStyle(Paint.Style.FILL);
        this.f358117o = paint4;
        Paint paint5 = new Paint();
        paint5.setAntiAlias(true);
        paint5.setColor(((Number) ((oh5.n) gVarA6).getValue()).intValue());
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeWidth(f());
        this.f358118p = paint5;
    }

    public final float a() {
        return ((Number) ((oh5.n) this.f358108f).getValue()).floatValue();
    }

    public final float b() {
        return ((Number) ((oh5.n) this.f358109g).getValue()).floatValue();
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        uo0.g0 state;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        MJID mjid = this.f358103a;
        if (mjid == null) {
            return;
        }
        BaseTimelineView baseTimelineView = context.f358282a;
        DurationModifyTimelineView durationModifyTimelineView = baseTimelineView instanceof DurationModifyTimelineView ? (DurationModifyTimelineView) baseTimelineView : null;
        if (durationModifyTimelineView == null || (state = durationModifyTimelineView.getState()) == null) {
            return;
        }
        boolean z16 = this.f358119q;
        RectF rectF = this.f358105c;
        RectF rectF2 = this.f358104b;
        if (!z16) {
            mq0.h hVar = context.f358284c;
            rectF2.set(hVar.b(mjid, true));
            rectF.set(hVar.d(mjid, true));
        }
        canvas.drawRect(rectF2, this.f358117o);
        int iOrdinal = state.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            float f16 = 2;
            canvas.drawRect((f() / f16) + rectF2.left, (f() / f16) + rectF2.top, rectF2.right - (f() / f16), rectF2.bottom - (f() / f16), this.f358118p);
            return;
        }
        float f17 = rectF2.left;
        float f18 = rectF2.top;
        float f19 = rectF.bottom;
        Paint paint = this.f358115m;
        canvas.drawLine(f17, f18, f17, f19, paint);
        float f26 = rectF2.right;
        canvas.drawLine(f26, rectF2.top, f26, rectF.bottom, paint);
        RectF rectF3 = this.f358106d;
        float f27 = rectF.left;
        oh5.g gVar = this.f358111i;
        float f28 = 2;
        rectF3.set(f27 - ((Number) ((oh5.n) gVar).getValue()).floatValue(), rectF.top - (b() / f28), rectF.left, rectF.bottom + (b() / f28));
        Path path = this.f358110h;
        path.reset();
        path.moveTo(rectF3.left + a(), rectF3.top);
        path.lineTo(rectF3.right, rectF3.top);
        path.lineTo(rectF3.right, rectF3.bottom);
        path.lineTo(rectF3.left + a(), rectF3.bottom);
        float f29 = rectF3.left;
        float f36 = rectF3.bottom;
        path.quadTo(f29, f36, f29, f36 - a());
        path.lineTo(rectF3.left, rectF3.top + a());
        float f37 = rectF3.left;
        path.quadTo(f37, rectF3.top, a() + f37, rectF3.top);
        path.close();
        Paint paint2 = this.f358114l;
        canvas.drawPath(path, paint2);
        float fCenterX = rectF3.centerX();
        float fCenterY = rectF3.centerY();
        float fE = fCenterY - (e() / f28);
        float fE2 = fCenterY + (e() / f28);
        Paint paint3 = this.f358116n;
        canvas.drawLine(fCenterX, fE, fCenterX, fE2, paint3);
        RectF rectF4 = this.f358107e;
        rectF4.set(rectF.right, rectF.top - (b() / f28), rectF.right + ((Number) ((oh5.n) gVar).getValue()).floatValue(), rectF.bottom + (b() / f28));
        path.reset();
        path.moveTo(rectF4.left, rectF4.top);
        path.lineTo(rectF4.left, rectF4.bottom);
        path.lineTo(rectF4.right - a(), rectF4.bottom);
        float f38 = rectF4.right;
        float f39 = rectF4.bottom;
        path.quadTo(f38, f39, f38, f39 - a());
        path.lineTo(rectF4.right, rectF4.top + a());
        float f46 = rectF4.right;
        path.quadTo(f46, rectF4.top, f46 - a(), rectF4.top);
        path.lineTo(rectF4.left, rectF4.top);
        path.close();
        canvas.drawPath(path, paint2);
        float fCenterX2 = rectF4.centerX();
        float fCenterY2 = rectF4.centerY();
        canvas.drawLine(fCenterX2, fCenterY2 - (e() / f28), fCenterX2, fCenterY2 + (e() / f28), paint3);
    }

    public final float e() {
        return ((Number) ((oh5.n) this.f358112j).getValue()).floatValue();
    }

    public final float f() {
        return ((Number) this.f358113k.getValue()).floatValue();
    }
}
