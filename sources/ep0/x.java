package ep0;

import android.graphics.RectF;
import android.view.ViewGroup;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.segments.ClipSegment;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g0 f222635d;

    /* renamed from: e */
    public final /* synthetic */ ClipSegment f222636e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(g0 g0Var, ClipSegment clipSegment) {
        super(0);
        this.f222635d = g0Var;
        this.f222636e = clipSegment;
    }

    @Override // di5.a
    public Object invoke() {
        float fWidth;
        int width;
        g0 g0Var = this.f222635d;
        jq0.p pVarG4 = g0Var.g4();
        pVarG4.f282081c = jq0.o.f282078e;
        ((jq0.l) pVarG4.f282088a).a();
        ClipSegment clipSegment = this.f222636e;
        AspectRatio aspectRatioO1 = clipSegment.o1();
        Float fValueOf = aspectRatioO1 != null ? Float.valueOf((float) aspectRatioO1.f29812b) : null;
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            jq0.b bVarH4 = g0Var.h4();
            bVarH4.f282026d = fFloatValue;
            jq0.l lVar = (jq0.l) bVarH4.f282088a;
            lVar.f282070a.f282072a.requestLayout();
            float f16 = bVarH4.f282026d;
            float f17 = bVarH4.f282029g;
            float f18 = bVarH4.f282030h;
            boolean z16 = f17 / f18 < f16;
            RectF rectF = bVarH4.f282027e;
            if (z16) {
                int i16 = bVarH4.f282024b;
                float f19 = f17 - (i16 * 2);
                if (f19 > 0.0f) {
                    float f26 = f19 / f16;
                    float f27 = (f18 - f26) / 2.0f;
                    float f28 = i16;
                    rectF.set(f28, f27, f19 + f28, f26 + f27);
                }
            } else {
                int i17 = bVarH4.f282025c;
                float f29 = f18 - (i17 * 2);
                if (f29 > 0.0f) {
                    float f36 = f16 * f29;
                    float f37 = (f17 - f36) / 2.0f;
                    float f38 = i17;
                    rectF.set(f37, f38, f36 + f37, f29 + f38);
                }
            }
            lVar.a();
            g0Var.G.set(g0Var.k4());
        }
        AspectRatio aspectRatioO12 = clipSegment.o1();
        Float fValueOf2 = aspectRatioO12 != null ? Float.valueOf((float) aspectRatioO12.f29812b) : null;
        if (fValueOf2 != null) {
            float fFloatValue2 = fValueOf2.floatValue();
            ViewGroup viewGroupP4 = g0Var.p4();
            if (fFloatValue2 < g0Var.n4()) {
                fWidth = g0Var.k4().height();
                width = viewGroupP4.getHeight();
            } else {
                fWidth = g0Var.k4().width();
                width = viewGroupP4.getWidth();
            }
            g0Var.f222592J = fWidth / width;
        }
        kotlinx.coroutines.l.d(g0Var.getMainScope(), null, null, new w(g0Var, clipSegment, null), 3, null);
        return oh5.f0.f319900a;
    }
}
