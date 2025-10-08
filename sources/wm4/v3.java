package wm4;

import android.opengl.Matrix;

/* loaded from: classes13.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f393952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(k4 k4Var) {
        super(1);
        this.f393952d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float[] m16 = (float[]) obj;
        kotlin.jvm.internal.o.g(m16, "m");
        if (this.f393952d.f393820e) {
            Matrix.scaleM(m16, 0, 1.0f, -1.0f, 1.0f);
        }
        return oh5.f0.f319900a;
    }
}
