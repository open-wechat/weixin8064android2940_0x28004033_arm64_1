package kj3;

import android.graphics.Matrix;
import oh5.f0;

/* loaded from: classes10.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f290659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(2);
        this.f290659d = vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Matrix m16 = (Matrix) obj;
        ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        v vVar = this.f290659d;
        vVar.getTouchTracker().f270595g.set(m16);
        vVar.postInvalidate();
        return f0.f319900a;
    }
}
