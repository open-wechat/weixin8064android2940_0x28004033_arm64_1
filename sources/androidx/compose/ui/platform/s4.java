package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes3.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final s4 f6415d = new s4();

    public s4() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        Matrix matrix = (Matrix) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        matrix.set(view.getMatrix());
        return oh5.f0.f319900a;
    }
}
