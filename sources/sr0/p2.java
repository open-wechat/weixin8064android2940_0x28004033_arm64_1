package sr0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import com.tencent.maas.base.MJID;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class p2 implements tr0.c {
    public final oh5.g A;
    public final Paint B;

    /* renamed from: a, reason: collision with root package name */
    public final RectF f358160a;

    /* renamed from: b, reason: collision with root package name */
    public float f358161b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f358162c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f358163d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f358164e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f358165f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f358166g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f358167h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f358168i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f358169j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f358170k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f358171l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f358172m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f358173n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f358174o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f358175p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f358176q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f358177r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f358178s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f358179t;

    /* renamed from: u, reason: collision with root package name */
    public final Path f358180u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f358181v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f358182w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f358183x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f358184y;

    /* renamed from: z, reason: collision with root package name */
    public final Paint f358185z;

    public p2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358160a = new RectF();
        this.f358162c = new RectF();
        this.f358163d = new RectF();
        this.f358164e = new RectF();
        this.f358165f = new RectF();
        this.f358166g = new RectF();
        this.f358167h = oh5.h.a(new g2(context));
        this.f358168i = oh5.h.a(new a2(context));
        this.f358169j = oh5.h.a(new v1(context));
        this.f358170k = oh5.h.a(new w1(context));
        this.f358171l = oh5.h.a(new x1(context));
        this.f358172m = oh5.h.a(new y1(context));
        this.f358173n = oh5.h.a(new z1(context));
        this.f358174o = oh5.h.a(new o2(context));
        this.f358175p = oh5.h.a(new n2(context));
        this.f358176q = oh5.h.a(new m2(context));
        this.f358177r = oh5.h.a(new e2(context));
        oh5.g gVarA = oh5.h.a(new c2(context));
        this.f358178s = oh5.h.a(new b2(context));
        this.f358179t = oh5.h.a(new d2(context));
        this.f358180u = new Path();
        this.f358181v = oh5.h.a(new l2(context));
        oh5.g gVarA2 = oh5.h.a(new k2(context));
        this.f358182w = oh5.h.a(new j2(context));
        oh5.g gVarA3 = oh5.h.a(new h2(context));
        oh5.g gVarA4 = oh5.h.a(new i2(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) ((oh5.n) gVarA3).getValue()).intValue());
        paint.setStyle(Paint.Style.FILL);
        this.f358183x = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(((Number) ((oh5.n) gVarA4).getValue()).intValue());
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(((Number) ((oh5.n) gVarA2).getValue()).floatValue());
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.f358184y = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(-1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(e());
        this.f358185z = paint3;
        this.A = oh5.h.a(new f2(this));
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setColor(((Number) ((oh5.n) gVarA).getValue()).intValue());
        paint4.setStyle(Paint.Style.FILL);
        this.B = paint4;
    }

    public final float a() {
        return ((Number) ((oh5.n) this.f358169j).getValue()).floatValue();
    }

    public final float b() {
        return ((Number) ((oh5.n) this.f358172m).getValue()).floatValue();
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        Object next;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        pq0.a0 a0Var = context.f358283b;
        Iterator it = ((ArrayList) a0Var.f329777g.f329857e).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MJID mjid = ((pq0.r) next).f329848b;
            pq0.r rVarN = a0Var.n();
            if (kotlin.jvm.internal.o.b(mjid, rVarN != null ? rVarN.f329848b : null)) {
                break;
            }
        }
        pq0.c cVar = next instanceof pq0.c ? (pq0.c) next : null;
        if (cVar != null) {
            bg.m mVar = bg.m.Transition;
            bg.m mVar2 = cVar.f329849c;
            if (mVar2 == mVar) {
                return;
            }
            mq0.h hVar = context.f358284c;
            MJID mjid2 = cVar.f329848b;
            Rect rectC = mq0.h.c(hVar, mjid2, false, 2, null);
            Objects.toString(rectC);
            RectF rectF = this.f358160a;
            rectF.set(rectC);
            if (d(rectF, context.f358285d)) {
                if (!a0Var.E(mjid2)) {
                    rectF.right -= this.f358161b / 2;
                }
                if (!a0Var.D(mjid2)) {
                    rectF.left += this.f358161b / 2;
                }
                lq0.e eVarR = a0Var.r();
                lq0.e eVar = lq0.e.f299255d;
                Paint paint = this.f358185z;
                if (eVarR == eVar) {
                    canvas.drawRoundRect(rectF, b(), b(), paint);
                    return;
                }
                if (ph5.z.E(new lq0.e[]{lq0.e.f299256e, lq0.e.f299258g, lq0.e.f299257f}, a0Var.r())) {
                    RectF rectF2 = this.f358162c;
                    float f16 = rectF.left;
                    oh5.g gVar = this.f358181v;
                    float f17 = 2;
                    rectF2.set(f16 - ((Number) ((oh5.n) gVar).getValue()).floatValue(), rectF.top - (e() / f17), rectF.left, rectF.bottom + (e() / f17));
                    RectF rectF3 = this.f358163d;
                    rectF3.set(rectF.right, rectF.top - (e() / f17), rectF.right + ((Number) ((oh5.n) gVar).getValue()).floatValue(), rectF.bottom + (e() / f17));
                    float f18 = rectF.left;
                    float f19 = rectF.top;
                    canvas.drawLine(f18, f19, rectF.right, f19, paint);
                    float f26 = rectF.left;
                    float f27 = rectF.bottom;
                    canvas.drawLine(f26, f27, rectF.right, f27, paint);
                    Path path = this.f358180u;
                    path.reset();
                    path.moveTo(rectF2.left + b(), rectF2.top);
                    path.lineTo(rectF2.right, rectF2.top);
                    path.lineTo(rectF2.right, rectF2.bottom);
                    path.lineTo(rectF2.left + b(), rectF2.bottom);
                    float f28 = rectF2.left;
                    float f29 = rectF2.bottom;
                    path.quadTo(f28, f29, f28, f29 - b());
                    path.lineTo(rectF2.left, rectF2.top + b());
                    float f36 = rectF2.left;
                    path.quadTo(f36, rectF2.top, b() + f36, rectF2.top);
                    path.close();
                    Paint paint2 = this.f358183x;
                    canvas.drawPath(path, paint2);
                    float fCenterX = rectF2.centerX();
                    float fCenterY = rectF2.centerY();
                    float f37 = fCenterY - (f() / f17);
                    float f38 = fCenterY + (f() / f17);
                    Paint paint3 = this.f358184y;
                    canvas.drawLine(fCenterX, f37, fCenterX, f38, paint3);
                    path.reset();
                    path.moveTo(rectF3.left, rectF3.top);
                    path.lineTo(rectF3.left, rectF3.bottom);
                    path.lineTo(rectF3.right - b(), rectF3.bottom);
                    float f39 = rectF3.right;
                    float f46 = rectF3.bottom;
                    path.quadTo(f39, f46, f39, f46 - b());
                    path.lineTo(rectF3.right, rectF3.top + b());
                    float f47 = rectF3.right;
                    path.quadTo(f47, rectF3.top, f47 - b(), rectF3.top);
                    path.lineTo(rectF3.left, rectF3.top);
                    path.close();
                    canvas.drawPath(path, paint2);
                    float fCenterX2 = rectF3.centerX();
                    float fCenterY2 = rectF3.centerY();
                    canvas.drawLine(fCenterX2, fCenterY2 - (f() / f17), fCenterX2, fCenterY2 + (f() / f17), paint3);
                    String str = String.format("%.1fS", Arrays.copyOf(new Object[]{Double.valueOf(cVar.g().toSeconds())}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    Rect rect = new Rect();
                    oh5.g gVar2 = this.A;
                    ((TextPaint) ((oh5.n) gVar2).getValue()).getTextBounds(str, 0, str.length(), rect);
                    float f48 = rectF.left;
                    oh5.g gVar3 = this.f358175p;
                    float fFloatValue = f48 + ((Number) ((oh5.n) gVar3).getValue()).floatValue();
                    float fFloatValue2 = rectF.top + ((Number) ((oh5.n) this.f358174o).getValue()).floatValue();
                    RectF rectF4 = this.f358164e;
                    oh5.g gVar4 = this.f358177r;
                    rectF4.set(fFloatValue, fFloatValue2, rect.width() + fFloatValue + (((Number) ((oh5.n) gVar4).getValue()).floatValue() * f17), ((Number) ((oh5.n) this.f358178s).getValue()).floatValue() + fFloatValue2);
                    float fB = b();
                    float fB2 = b();
                    Paint paint4 = this.B;
                    canvas.drawRoundRect(rectF4, fB, fB2, paint4);
                    canvas.drawText(str, rectF4.left + ((Number) ((oh5.n) gVar4).getValue()).floatValue(), rectF4.top + rect.height() + ((rectF4.height() - rect.height()) / f17), (TextPaint) ((oh5.n) gVar2).getValue());
                    if (mVar2 != bg.m.ImageClip) {
                        RectF rectF5 = this.f358165f;
                        float fFloatValue3 = rectF.left + ((Number) ((oh5.n) gVar3).getValue()).floatValue();
                        float f49 = rectF4.bottom;
                        oh5.g gVar5 = this.f358176q;
                        rectF5.set(fFloatValue3, f49 + ((Number) ((oh5.n) gVar5).getValue()).floatValue(), rectF.left + ((Number) ((oh5.n) gVar3).getValue()).floatValue() + ((Number) ((oh5.n) this.f358171l).getValue()).floatValue(), rectF4.bottom + ((Number) ((oh5.n) gVar5).getValue()).floatValue() + ((Number) ((oh5.n) this.f358170k).getValue()).floatValue());
                        RectF rectF6 = this.f358166g;
                        rectF6.set(rectF5.left + ((rectF5.width() - a()) / f17), rectF5.top + ((rectF5.height() - a()) / f17), rectF5.right - ((rectF5.width() - a()) / f17), rectF5.bottom - ((rectF5.height() - a()) / f17));
                        canvas.drawRoundRect(rectF5, b(), b(), paint4);
                        if (cVar.A()) {
                            canvas.drawBitmap((Bitmap) ((oh5.n) this.f358168i).getValue(), (Rect) null, rectF6, (Paint) null);
                        } else {
                            canvas.drawBitmap((Bitmap) ((oh5.n) this.f358167h).getValue(), (Rect) null, rectF6, (Paint) null);
                        }
                    }
                }
            }
        }
    }

    public final float e() {
        return ((Number) this.f358173n.getValue()).floatValue();
    }

    public final float f() {
        return ((Number) ((oh5.n) this.f358182w).getValue()).floatValue();
    }
}
