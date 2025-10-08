package xm2;

import android.graphics.Matrix;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f425278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Matrix matrix) {
        super(1);
        this.f425278d = matrix;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Matrix it = (Matrix) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.set(this.f425278d);
        return Boolean.TRUE;
    }
}
