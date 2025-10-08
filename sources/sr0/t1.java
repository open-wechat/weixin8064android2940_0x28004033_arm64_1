package sr0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes3.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final RectF f358201a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f358202b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f358203c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f358204d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f358205e;

    /* renamed from: f, reason: collision with root package name */
    public final Path f358206f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f358207g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f358208h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f358209i;

    /* renamed from: j, reason: collision with root package name */
    public final Paint f358210j;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f358211k;

    public t1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358201a = new RectF();
        this.f358202b = new RectF();
        this.f358203c = new RectF();
        this.f358204d = oh5.h.a(new m1(context));
        this.f358205e = oh5.h.a(new n1(context));
        this.f358206f = new Path();
        this.f358207g = oh5.h.a(new s1(context));
        oh5.g gVarA = oh5.h.a(new r1(context));
        this.f358208h = oh5.h.a(new q1(context));
        oh5.g gVarA2 = oh5.h.a(new o1(context));
        oh5.g gVarA3 = oh5.h.a(new p1(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) ((oh5.n) gVarA2).getValue()).intValue());
        paint.setStyle(Paint.Style.FILL);
        this.f358209i = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(((Number) ((oh5.n) gVarA3).getValue()).intValue());
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(((Number) ((oh5.n) gVarA).getValue()).floatValue());
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.f358210j = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(c());
        this.f358211k = paint3;
    }

    public final void a(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        RectF rectF = this.f358202b;
        RectF rectF2 = this.f358201a;
        float f16 = rectF2.left;
        oh5.g gVar = this.f358207g;
        float f17 = 2;
        rectF.set(f16 - ((Number) ((oh5.n) gVar).getValue()).floatValue(), rectF2.top - (c() / f17), rectF2.left, rectF2.bottom + (c() / f17));
        RectF rectF3 = this.f358203c;
        rectF3.set(rectF2.right, rectF2.top - (c() / f17), rectF2.right + ((Number) ((oh5.n) gVar).getValue()).floatValue(), rectF2.bottom + (c() / f17));
        float f18 = rectF2.left;
        float f19 = rectF2.top;
        float f26 = rectF2.right;
        Paint paint = this.f358211k;
        canvas.drawLine(f18, f19, f26, f19, paint);
        float f27 = rectF2.left;
        float f28 = rectF2.bottom;
        canvas.drawLine(f27, f28, rectF2.right, f28, paint);
        Path path = this.f358206f;
        path.reset();
        path.moveTo(rectF.left + b(), rectF.top);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.left + b(), rectF.bottom);
        float f29 = rectF.left;
        float f36 = rectF.bottom;
        path.quadTo(f29, f36, f29, f36 - b());
        path.lineTo(rectF.left, rectF.top + b());
        float f37 = rectF.left;
        path.quadTo(f37, rectF.top, b() + f37, rectF.top);
        path.close();
        Paint paint2 = this.f358209i;
        canvas.drawPath(path, paint2);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fD = fCenterY - (d() / f17);
        float fD2 = fCenterY + (d() / f17);
        Paint paint3 = this.f358210j;
        canvas.drawLine(fCenterX, fD, fCenterX, fD2, paint3);
        path.reset();
        path.moveTo(rectF3.left, rectF3.top);
        path.lineTo(rectF3.left, rectF3.bottom);
        path.lineTo(rectF3.right - b(), rectF3.bottom);
        float f38 = rectF3.right;
        float f39 = rectF3.bottom;
        path.quadTo(f38, f39, f38, f39 - b());
        path.lineTo(rectF3.right, rectF3.top + b());
        float f46 = rectF3.right;
        path.quadTo(f46, rectF3.top, f46 - b(), rectF3.top);
        path.lineTo(rectF3.left, rectF3.top);
        path.close();
        canvas.drawPath(path, paint2);
        float fCenterX2 = rectF3.centerX();
        float fCenterY2 = rectF3.centerY();
        canvas.drawLine(fCenterX2, fCenterY2 - (d() / f17), fCenterX2, fCenterY2 + (d() / f17), paint3);
    }

    public final float b() {
        return ((Number) ((oh5.n) this.f358204d).getValue()).floatValue();
    }

    public final float c() {
        return ((Number) this.f358205e.getValue()).floatValue();
    }

    public final float d() {
        return ((Number) ((oh5.n) this.f358208h).getValue()).floatValue();
    }
}
