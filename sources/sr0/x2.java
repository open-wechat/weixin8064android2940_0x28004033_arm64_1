package sr0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class x2 implements tr0.c {

    /* renamed from: a */
    public final oh5.g f358245a;

    /* renamed from: b */
    public final oh5.g f358246b;

    /* renamed from: c */
    public final oh5.g f358247c;

    /* renamed from: d */
    public final Paint f358248d;

    /* renamed from: e */
    public final Paint f358249e;

    /* renamed from: f */
    public float f358250f;

    /* renamed from: g */
    public final float f358251g;

    /* renamed from: h */
    public final Rect f358252h;

    /* renamed from: i */
    public final double f358253i;

    public x2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        oh5.g gVarA = oh5.h.a(new q2(context));
        oh5.g gVarA2 = oh5.h.a(new v2(context));
        this.f358245a = oh5.h.a(new t2(context));
        oh5.g gVarA3 = oh5.h.a(new r2(context));
        this.f358246b = oh5.h.a(new s2(context));
        this.f358247c = oh5.h.a(new w2(context));
        oh5.h.a(new u2(context));
        Paint paint = new Paint();
        paint.setColor(((Number) ((oh5.n) gVarA).getValue()).intValue());
        int i16 = (int) (255 * 0.3f);
        paint.setAlpha(i16);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(((Number) ((oh5.n) gVarA3).getValue()).floatValue());
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f358248d = paint;
        Paint paint2 = new Paint();
        paint2.setColor(((Number) ((oh5.n) gVarA).getValue()).intValue());
        paint2.setAlpha(i16);
        paint2.setAntiAlias(true);
        paint2.setTextSize(((Number) ((oh5.n) gVarA2).getValue()).floatValue());
        this.f358249e = paint2;
        this.f358252h = new Rect();
        this.f358253i = 1.5d;
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        float f16 = fontMetrics.descent;
        this.f358251g = ((f16 - fontMetrics.ascent) / 2) - f16;
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        int i16;
        int i17;
        String string;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        mq0.h hVar = context.f358284c;
        float fFloatValue = hVar.f306222d.f306211r.f419669b - ((Number) ((oh5.n) this.f358245a).getValue()).floatValue();
        float fFloatValue2 = fFloatValue - ((Number) ((oh5.n) this.f358246b).getValue()).floatValue();
        float fFloatValue3 = ((Number) ((oh5.n) this.f358247c).getValue()).floatValue();
        mq0.i timelineLayoutType = context.f358282a.getTimelineLayoutType();
        pq0.a0 a0Var = context.f358283b;
        double dS = (fFloatValue3 / a0Var.s(timelineLayoutType)) * this.f358253i;
        double d16 = dS > 10.0d ? 20000.0d : dS > 5.0d ? 10000.0d : dS > 3.0d ? 6000.0d : dS > 2.0d ? 4000.0d : dS > 1.0d ? 2000.0d : dS > 0.5d ? 1000.0d : dS > 0.3333333333333333d ? 666.6666666666666d : dS > 0.16666666666666666d ? 333.3333333333333d : dS > 0.1d ? 200.0d : dS > 0.06666666666666667d ? 133.33333333333334d : 66.66666666666667d;
        this.f358250f = (fFloatValue2 + fFloatValue) / 2;
        double d17 = 1000;
        int iS = (int) ((d16 / d17) * a0Var.s(r7.getTimelineLayoutType()));
        int i18 = iS / 2;
        int i19 = hVar.f306222d.f306211r.f419668a;
        int iE = hVar.e();
        x3.d dVar = hVar.f306222d.f306211r;
        int i26 = iE - dVar.f419670c;
        Rect rect = context.f358285d;
        int i27 = rect.left - dVar.f419668a;
        int i28 = i19 + ((i27 < 0 ? 0 : i27 / iS) * iS);
        if (iS <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + iS + '.');
        }
        int iA = xh5.b.a(i28, i26, iS);
        if (i28 <= iA) {
            while (i28 <= rect.right) {
                double milliseconds = hVar.f306222d.f306212s.timeForPixelOffset(i28).toMilliseconds();
                float f16 = i28;
                mq0.h hVar2 = hVar;
                if (d16 >= 1000.0d) {
                    int iA2 = fi5.d.a(milliseconds / d17);
                    string = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iA2 / 60), Integer.valueOf(iA2 % 60)}, 2));
                    kotlin.jvm.internal.o.f(string, "format(...)");
                    i16 = iS;
                    i17 = i18;
                } else {
                    int iA3 = fi5.d.a(milliseconds / d16);
                    i16 = iS;
                    i17 = i18;
                    int iA4 = fi5.d.a(2000 / d16);
                    int i29 = iA3 % iA4;
                    if (i29 == 0) {
                        int iA5 = fi5.d.a(milliseconds / d17);
                        string = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iA5 / 60), Integer.valueOf(iA5 % 60)}, 2));
                        kotlin.jvm.internal.o.f(string, "format(...)");
                    } else {
                        int i36 = (30 / iA4) * i29;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(i36);
                        sb6.append('F');
                        string = sb6.toString();
                    }
                }
                Paint paint = this.f358249e;
                paint.getTextBounds(string, 0, string.length(), this.f358252h);
                canvas.drawText(string, f16 - ((r13.left + r13.right) / 2.0f), this.f358250f + this.f358251g, paint);
                int i37 = i17;
                if (i28 + i17 <= rect.right) {
                    canvas.drawPoint(f16 + i37, this.f358250f, this.f358248d);
                }
                if (i28 == iA) {
                    return;
                }
                i28 += i16;
                i18 = i37;
                hVar = hVar2;
                iS = i16;
            }
        }
    }
}
