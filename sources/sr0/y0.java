package sr0;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;

/* loaded from: classes12.dex */
public final class y0 extends tr0.h {

    /* renamed from: g */
    public final oh5.g f358257g;

    /* renamed from: h */
    public final oh5.g f358258h;

    /* renamed from: i */
    public final t1 f358259i;

    /* renamed from: j */
    public final b3 f358260j;

    /* renamed from: k */
    public final oh5.g f358261k;

    /* renamed from: l */
    public final Paint f358262l;

    /* renamed from: m */
    public final Paint f358263m;

    /* renamed from: n */
    public final TextPaint f358264n;

    /* renamed from: o */
    public final TextPaint f358265o;

    /* renamed from: p */
    public final Paint f358266p;

    /* renamed from: q */
    public final oh5.g f358267q;

    /* renamed from: r */
    public final oh5.g f358268r;

    /* renamed from: s */
    public final oh5.g f358269s;

    /* renamed from: t */
    public final oh5.g f358270t;

    /* renamed from: u */
    public long f358271u;

    /* renamed from: v */
    public final RectF f358272v;

    /* renamed from: w */
    public final RectF f358273w;

    /* renamed from: x */
    public final RectF f358274x;

    /* renamed from: y */
    public final Rect f358275y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f358257g = oh5.h.a(new o0(this));
        this.f358258h = oh5.h.a(new v0(this, context));
        this.f358259i = new t1(context);
        this.f358260j = new b3(context);
        this.f358261k = oh5.h.a(new q0(context));
        oh5.g gVarA = oh5.h.a(new u0(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(((Number) ((oh5.n) gVarA).getValue()).intValue());
        this.f358262l = paint;
        oh5.g gVarA2 = oh5.h.a(new w0(context));
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(((Number) ((oh5.n) gVarA2).getValue()).intValue());
        this.f358263m = paint2;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(-1);
        textPaint.setTextSize((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 11));
        textPaint.setTextAlign(Paint.Align.LEFT);
        this.f358264n = textPaint;
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setAntiAlias(true);
        textPaint2.setColor(-1);
        textPaint2.setTextSize((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 8));
        textPaint2.setTextAlign(Paint.Align.LEFT);
        this.f358265o = textPaint2;
        oh5.g gVarA3 = oh5.h.a(new r0(context));
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(((Number) ((oh5.n) gVarA3).getValue()).intValue());
        this.f358266p = paint3;
        this.f358267q = oh5.h.a(new s0(context));
        this.f358268r = oh5.h.a(new x0(context));
        this.f358269s = oh5.h.a(new p0(context));
        this.f358270t = oh5.h.a(new t0(context));
        this.f358271u = System.currentTimeMillis();
        this.f358272v = new RectF();
        this.f358273w = new RectF();
        this.f358274x = new RectF();
        this.f358275y = new Rect();
    }

    public static final float a(y0 y0Var) {
        return ((Number) ((oh5.n) y0Var.f358261k).getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x012f  */
    @Override // tr0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.graphics.Canvas r10, sr0.z2 r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr0.y0.c(android.graphics.Canvas, sr0.z2):void");
    }
}
