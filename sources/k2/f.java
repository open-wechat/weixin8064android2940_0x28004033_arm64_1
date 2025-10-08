package k2;

import j1.c2;
import j1.n;
import j1.o1;
import j1.y0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import v1.t;

/* loaded from: classes12.dex */
public final class f extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f285726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f285727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, a aVar) {
        super(3);
        this.f285726d = eVar;
        this.f285727e = aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        t composed = (t) obj;
        ((Number) obj3).intValue();
        o.g(composed, "$this$composed");
        y0 y0Var = (y0) ((j1.o) obj2);
        y0Var.U(410346167);
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        Object obj4 = n.f275719a;
        if (objY == obj4) {
            o1 o1Var = new o1(c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(o1Var);
            objY = o1Var;
        }
        y0Var.o(false);
        x0 x0Var = ((o1) objY).f275755d;
        y0Var.o(false);
        y0Var.U(100475863);
        e eVar = this.f285726d;
        if (eVar == null) {
            y0Var.U(-492369756);
            Object objY2 = y0Var.y();
            if (objY2 == obj4) {
                objY2 = new e();
                y0Var.g0(objY2);
            }
            y0Var.o(false);
            eVar = (e) objY2;
        }
        y0Var.o(false);
        y0Var.U(1618982084);
        a aVar = this.f285727e;
        boolean zE = y0Var.e(aVar) | y0Var.e(eVar) | y0Var.e(x0Var);
        Object objY3 = y0Var.y();
        if (zE || objY3 == obj4) {
            eVar.f285724b = x0Var;
            objY3 = new k(eVar, aVar);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        k kVar = (k) objY3;
        y0Var.o(false);
        return kVar;
    }
}
