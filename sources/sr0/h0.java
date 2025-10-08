package sr0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ElementSegment;

/* loaded from: classes12.dex */
public abstract class h0 implements tr0.c {

    /* renamed from: a */
    public final RectF f358074a = new RectF();

    /* renamed from: b */
    public final /* synthetic */ y0 f358075b;

    public h0(y0 y0Var) {
        this.f358075b = y0Var;
    }

    public final void f(Canvas canvas, float[] decibels, pq0.q qVar) {
        float milliseconds;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(decibels, "decibels");
        y0 y0Var = this.f358075b;
        b3 b3Var = y0Var.f358260j;
        RectF borderRect = this.f358074a;
        b3Var.getClass();
        kotlin.jvm.internal.o.g(borderRect, "borderRect");
        b3Var.f358032a.set(borderRect);
        b3 b3Var2 = y0Var.f358260j;
        b3Var2.getClass();
        float milliseconds2 = 0.0f;
        if (qVar != null) {
            ElementSegment elementSegment = qVar.f329810f;
            milliseconds = (float) (elementSegment.i0().toMilliseconds() / elementSegment.p0().toMilliseconds());
        } else {
            milliseconds = 0.0f;
        }
        if (qVar != null) {
            ElementSegment elementSegment2 = qVar.f329810f;
            elementSegment2.getClass();
            MJTime mJTimeX = MJTime.ZeroTime;
            Timeline timelineD = elementSegment2.D();
            if (timelineD != null) {
                mJTimeX = ElementSegment.X(elementSegment2, timelineD);
            }
            milliseconds2 = (float) (mJTimeX.toMilliseconds() / elementSegment2.p0().toMilliseconds());
        }
        Float fB0 = ph5.z.b0(decibels);
        if (fB0 != null) {
            b3Var2.f358035d = fB0.floatValue();
            Float fD0 = ph5.z.d0(decibels);
            if (fD0 != null) {
                b3Var2.f358036e = fD0.floatValue();
                canvas.save();
                RectF rectF = b3Var2.f358032a;
                canvas.clipRect(rectF);
                float fWidth = rectF.width() / ((1 - milliseconds) - milliseconds2);
                float length = fWidth / decibels.length;
                float f16 = rectF.bottom;
                float f17 = rectF.left - (fWidth * milliseconds);
                Path path = b3Var2.f358034c;
                path.reset();
                path.moveTo(f17, f16);
                for (float f18 : decibels) {
                    f17 += length;
                    float f19 = b3Var2.f358036e;
                    path.lineTo(f17, f16 - (((f18 - f19) / (b3Var2.f358035d - f19)) * (rectF.height() * 0.714f)));
                }
                path.lineTo(f17, f16);
                path.close();
                canvas.drawPath(path, b3Var2.f358033b);
                canvas.restore();
            }
        }
    }
}
