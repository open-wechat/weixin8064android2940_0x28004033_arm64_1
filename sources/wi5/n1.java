package wi5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.v2;
import ti5.d2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o1 f392385d;

    /* renamed from: e */
    public final /* synthetic */ ti5.f f392386e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var, ti5.f fVar) {
        super(0);
        this.f392385d = o1Var;
        this.f392386e = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        o1 o1Var = this.f392385d;
        jk5.c0 c0Var = o1Var.K;
        d2 d2Var = o1Var.L;
        ti5.f fVar = this.f392386e;
        ui5.k annotations = ((ui5.b) fVar).getAnnotations();
        j0 j0Var = (j0) this.f392386e;
        ti5.c cVarJ = j0Var.j();
        kotlin.jvm.internal.o.f(cVarJ, "getKind(...)");
        ti5.p pVar = o1Var.L;
        x1 source = ((w) pVar).getSource();
        kotlin.jvm.internal.o.f(source, "getSource(...)");
        o1 o1Var2 = new o1(c0Var, d2Var, fVar, o1Var, annotations, cVarJ, source);
        o1.N.getClass();
        ik5.p0 p0Var = (ik5.p0) pVar;
        v2 v2VarD = p0Var.s0() == null ? null : v2.d(p0Var.u0());
        if (v2VarD == null) {
            return null;
        }
        ti5.r1 r1Var = j0Var.f392358p;
        ti5.r1 r1VarD = r1Var != null ? ((g) r1Var).d(v2VarD) : null;
        List listP0 = j0Var.p0();
        kotlin.jvm.internal.o.f(listP0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(((g) ((ti5.r1) it.next())).d(v2VarD));
        }
        l lVar = (l) pVar;
        List listL = lVar.l();
        List listV = o1Var.V();
        kk5.o0 o0Var = o1Var.f392355m;
        kotlin.jvm.internal.o.d(o0Var);
        o1Var2.x0(null, r1VarD, arrayList, listL, listV, o0Var, ti5.t0.f364909e, lVar.f392375i);
        return o1Var2;
    }
}
