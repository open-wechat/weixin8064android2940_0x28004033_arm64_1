package sr0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* loaded from: classes3.dex */
public final class x extends tr0.h {

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f358235g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f358236h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f358237i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f358238j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f358239k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f358240l;

    /* renamed from: m, reason: collision with root package name */
    public final TextPaint f358241m;

    /* renamed from: n, reason: collision with root package name */
    public final TextPaint f358242n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f358235g = oh5.h.a(new r(this, context));
        this.f358236h = oh5.h.a(new w(context));
        this.f358237i = oh5.h.a(new q(context));
        this.f358238j = oh5.h.a(new t(context));
        this.f358239k = oh5.h.a(new u(context));
        oh5.g gVarA = oh5.h.a(new p(context));
        oh5.g gVarA2 = oh5.h.a(new s(context));
        oh5.g gVarA3 = oh5.h.a(new v(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(((Number) ((oh5.n) gVarA).getValue()).intValue());
        this.f358240l = paint;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(((Number) ((oh5.n) gVarA2).getValue()).intValue());
        float f16 = 12;
        textPaint.setTextSize((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16));
        textPaint.setTextAlign(Paint.Align.LEFT);
        this.f358241m = textPaint;
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setAntiAlias(true);
        textPaint2.setColor(((Number) ((oh5.n) gVarA3).getValue()).intValue());
        textPaint2.setTextSize((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16));
        textPaint2.setTextAlign(Paint.Align.LEFT);
        this.f358242n = textPaint2;
    }

    public static final float a(x xVar) {
        return ((Number) ((oh5.n) xVar.f358237i).getValue()).floatValue();
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        ((o) ((oh5.n) this.f358235g).getValue()).c(canvas, context);
    }
}
