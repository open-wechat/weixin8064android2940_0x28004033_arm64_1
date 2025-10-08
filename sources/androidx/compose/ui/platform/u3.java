package androidx.compose.ui.platform;

import android.graphics.Matrix;

/* loaded from: classes12.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final u3 f6430d = new u3();

    public u3() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p2 rn6 = (p2) obj;
        Matrix matrix = (Matrix) obj2;
        kotlin.jvm.internal.o.g(rn6, "rn");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        rn6.r(matrix);
        return oh5.f0.f319900a;
    }
}
