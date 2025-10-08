package av1;

import android.graphics.Matrix;
import android.view.View;
import oh5.f0;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f9554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(2);
        this.f9554d = iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Matrix m16 = (Matrix) obj;
        ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        i iVar = this.f9554d;
        iVar.f9556b.f270595g.set(m16);
        Object obj3 = iVar.f9555a;
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
        ((View) obj3).invalidate();
        return f0.f319900a;
    }
}
