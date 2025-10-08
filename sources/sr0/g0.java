package sr0;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class g0 extends n {

    /* renamed from: d, reason: collision with root package name */
    public final RectF f358054d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f358055e;

    /* renamed from: f, reason: collision with root package name */
    public final int f358056f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f358057g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f358058h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f358059i;

    /* renamed from: j, reason: collision with root package name */
    public final Path f358060j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f358061k;

    /* renamed from: l, reason: collision with root package name */
    public final Path f358062l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f358063m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f358064n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f358065o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f358066p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f358067q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f358068r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f358069s;

    /* renamed from: t, reason: collision with root package name */
    public final Path f358070t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f358054d = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setAlpha(12);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f358055e = paint;
        this.f358056f = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 4);
        this.f358057g = new RectF();
        this.f358058h = new RectF();
        this.f358059i = new Rect();
        this.f358060j = new Path();
        this.f358061k = oh5.h.a(new a0(context));
        this.f358062l = new Path();
        this.f358063m = oh5.h.a(new f0(context));
        oh5.g gVarA = oh5.h.a(new e0(context));
        this.f358064n = oh5.h.a(new d0(context));
        oh5.g gVarA2 = oh5.h.a(new b0(context));
        oh5.g gVarA3 = oh5.h.a(new c0(context));
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(((Number) ((oh5.n) gVarA2).getValue()).intValue());
        paint2.setStyle(Paint.Style.FILL);
        this.f358065o = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(((Number) ((oh5.n) gVarA3).getValue()).intValue());
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(((Number) ((oh5.n) gVarA).getValue()).floatValue());
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.f358066p = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setColor(-1);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint4.setStrokeWidth(b());
        this.f358067q = paint4;
        this.f358068r = oh5.h.a(z.f358279d);
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(js4.m.a(context).getColor(R.color.acz, null));
        this.f358069s = paint5;
        this.f358070t = new Path();
    }

    public final float b() {
        return ((Number) this.f358061k.getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f3  */
    @Override // tr0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.graphics.Canvas r25, sr0.z2 r26) {
        /*
            Method dump skipped, instructions count: 1152
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr0.g0.c(android.graphics.Canvas, sr0.z2):void");
    }

    public final float e() {
        return ((Number) ((oh5.n) this.f358064n).getValue()).floatValue();
    }
}
