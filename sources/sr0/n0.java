package sr0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.maas.base.MJID;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class n0 extends h0 implements tr0.b {

    /* renamed from: c, reason: collision with root package name */
    public final int f358128c;

    /* renamed from: d, reason: collision with root package name */
    public final float f358129d;

    /* renamed from: e, reason: collision with root package name */
    public final float f358130e;

    /* renamed from: f, reason: collision with root package name */
    public final int f358131f;

    /* renamed from: g, reason: collision with root package name */
    public final int f358132g;

    /* renamed from: h, reason: collision with root package name */
    public final int f358133h;

    /* renamed from: i, reason: collision with root package name */
    public final int f358134i;

    /* renamed from: j, reason: collision with root package name */
    public final int f358135j;

    /* renamed from: k, reason: collision with root package name */
    public final int f358136k;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f358137l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f358138m;

    /* renamed from: n, reason: collision with root package name */
    public final RectF f358139n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f358140o;

    /* renamed from: p, reason: collision with root package name */
    public final RectF f358141p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f358142q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f358143r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f358144s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f358145t;

    /* renamed from: u, reason: collision with root package name */
    public final Path f358146u;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f358147v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ y0 f358148w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(y0 y0Var, Context context) {
        super(y0Var);
        kotlin.jvm.internal.o.g(context, "context");
        this.f358148w = y0Var;
        this.f358128c = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 2);
        this.f358129d = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 4);
        float f16 = 3;
        this.f358130e = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16);
        this.f358131f = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 12);
        this.f358132g = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16);
        this.f358133h = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16);
        this.f358134i = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16);
        this.f358135j = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 19);
        this.f358136k = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 16);
        this.f358137l = new Rect();
        this.f358138m = new Rect();
        this.f358139n = new RectF();
        this.f358140o = new RectF();
        this.f358141p = new RectF();
        this.f358142q = oh5.h.a(new m0(context));
        this.f358143r = oh5.h.a(new l0(context));
        this.f358144s = oh5.h.a(new k0(context));
        this.f358145t = oh5.h.a(new j0(context));
        this.f358146u = new Path();
        this.f358147v = new RectF();
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        pq0.a0 a0Var = context.f358283b;
        Iterator it = a0Var.f329777g.f329859g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pq0.q qVar = (pq0.q) it.next();
            MJID mjid = qVar.f329848b;
            pq0.r rVarN = a0Var.n();
            if (!kotlin.jvm.internal.o.b(mjid, rVarN != null ? rVarN.f329848b : null)) {
                h(canvas, context, qVar, false);
            }
        }
        pq0.r rVarN2 = a0Var.n();
        pq0.q qVar2 = rVarN2 instanceof pq0.q ? (pq0.q) rVarN2 : null;
        if (qVar2 != null) {
            h(canvas, context, qVar2, true);
        }
    }

    public final void g(Canvas canvas, RectF rectF) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        y0 y0Var = this.f358148w;
        canvas.save();
        canvas.rotate((((jCurrentTimeMillis - y0Var.f358271u) % 800) / 800) * 360.0f, rectF.centerX(), rectF.centerY());
        canvas.drawBitmap((Bitmap) ((oh5.n) y0Var.f358270t).getValue(), (Rect) null, rectF, (Paint) null);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.graphics.Canvas r38, sr0.z2 r39, pq0.q r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr0.n0.h(android.graphics.Canvas, sr0.z2, pq0.q, boolean):void");
    }
}
