package y1;

import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import j1.r4;
import j1.u2;
import j1.y0;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f428634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.l lVar) {
        super(3);
        this.f428634d = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        y0 y0Var = (y0) ((j1.o) obj2);
        y0Var.U(-1741761824);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = r4.c(null, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        a aVar = new a((u2) objY, this.f428634d);
        p2.f fVar = h.f428648a;
        boolean z16 = f3.f6243a;
        v1.t tVarA = v1.m.a(pVar, e3.f6234d, new g(aVar));
        y0Var.o(false);
        return tVarA;
    }
}
