package ri0;

import android.opengl.Matrix;

/* loaded from: classes4.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f346164d = new h1();

    public h1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float[] m16 = (float[]) obj;
        kotlin.jvm.internal.o.g(m16, "m");
        Matrix.scaleM(m16, 0, 1.0f, -1.0f, 1.0f);
        return oh5.f0.f319900a;
    }
}
