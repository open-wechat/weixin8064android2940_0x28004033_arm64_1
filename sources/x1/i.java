package x1;

import j1.y0;
import v1.t;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f419340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(di5.l lVar) {
        super(3);
        this.f419340d = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        t composed = (t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        y0 y0Var = (y0) ((j1.o) obj2);
        y0Var.U(-1689569019);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = new c();
            y0Var.g0(objY);
        }
        y0Var.o(false);
        t tVarP = composed.p(new g((c) objY, this.f419340d));
        y0Var.o(false);
        return tVarP;
    }
}
