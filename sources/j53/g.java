package j53;

import android.graphics.Matrix;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f277328d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Matrix it = (Matrix) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.postTranslate(0.0f, 0.0f);
        return Boolean.TRUE;
    }
}
