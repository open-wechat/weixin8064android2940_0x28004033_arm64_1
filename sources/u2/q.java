package u2;

import j1.y0;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f369090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(di5.l lVar) {
        super(3);
        this.f369090d = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        y0 y0Var = (y0) ((j1.o) obj2);
        y0Var.U(1495908050);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            AtomicInteger atomicInteger = p.f369087f;
            objY = Integer.valueOf(p.f369087f.addAndGet(1));
            y0Var.g0(objY);
        }
        y0Var.o(false);
        p pVar = new p(((Number) objY).intValue(), false, true, this.f369090d);
        y0Var.o(false);
        return pVar;
    }
}
