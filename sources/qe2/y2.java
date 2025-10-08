package qe2;

import java.util.Iterator;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tr1 f336323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f336324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(tr1 tr1Var, z2 z2Var) {
        super(0);
        this.f336323d = tr1Var;
        this.f336324e = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Object obj;
        tr1 tr1Var;
        z2 z2Var = this.f336324e;
        tr1 tr1Var2 = this.f336323d;
        if (tr1Var2 != null && (string = tr1Var2.getString(0)) != null) {
            Iterator it = z2Var.f336338i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                tr1 tr1Var3 = ((xd2.x) next).f422778d;
                if (kotlin.jvm.internal.o.b(tr1Var3 != null ? tr1Var3.getString(0) : null, string)) {
                    obj = next;
                    break;
                }
            }
            xd2.x xVar = (xd2.x) obj;
            if (xVar != null && ((tr1Var = xVar.f422778d) == null || z2Var.I3(tr1Var2, tr1Var))) {
                xVar.f422778d = tr1Var2;
            }
        }
        z2Var.N3("update", false);
        return oh5.f0.f319900a;
    }
}
