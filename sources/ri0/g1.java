package ri0;

import android.opengl.Matrix;

/* loaded from: classes13.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j1 f346159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(j1 j1Var) {
        super(1);
        this.f346159d = j1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float[] m16 = (float[]) obj;
        kotlin.jvm.internal.o.g(m16, "m");
        Matrix.scaleM(m16, 0, !this.f346159d.R ? 1.0f : -1.0f, -1.0f, 1.0f);
        return oh5.f0.f319900a;
    }
}
