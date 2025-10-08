package sr0;

import android.graphics.Canvas;
import android.graphics.RectF;

/* loaded from: classes12.dex */
public final class i0 extends h0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f358089c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(y0 y0Var) {
        super(y0Var);
        this.f358089c = y0Var;
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        pq0.e eVar = context.f358283b.I;
        double dPixelOffsetForTime = context.f358284c.f306222d.f306212s.pixelOffsetForTime(eVar.f329804b);
        int iCenterX = context.f358285d.centerX();
        RectF rectF = this.f358074a;
        RectF rectF2 = this.f358089c.f366721b;
        rectF.set((float) dPixelOffsetForTime, rectF2.top, iCenterX, rectF2.bottom);
        y0 y0Var = this.f358075b;
        canvas.drawRoundRect(rectF, y0.a(y0Var), y0.a(y0Var), y0Var.f358262l);
        f(canvas, eVar.f329805c, null);
    }
}
