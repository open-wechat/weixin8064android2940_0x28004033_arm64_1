package y62;

import java.util.LinkedList;
import wq4.l42;
import wq4.m42;
import wq4.pd1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class bg extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cg f430302b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(cg cgVar, Class cls) {
        super(cls);
        this.f430302b = cgVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        pd1 pd1Var;
        vh0.p pVar;
        m42 result = (m42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        ei0.v0 v0Var = qb2.nc.f334685c;
        Boolean boolValueOf = (v0Var == null || (pVar = v0Var.D) == null) ? null : Boolean.valueOf(pVar.i());
        cg cgVar = this.f430302b;
        com.tencent.mm.sdk.platformtools.m2.j(cgVar.f430372m, "isNormalMode=" + boolValueOf + ", recevie msg = " + ah0.b0.g(result), null);
        cgVar.f430373n = result.getByteString(1);
        qb2.p9 p9Var = qb2.nc.f334695h;
        l42 l42Var = new l42();
        l42Var.set(0, cgVar.f430373n);
        p9Var.h(43, l42Var);
        if (!kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) || (pd1Var = (pd1) result.getCustom(0)) == null) {
            return;
        }
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 20127);
        xa1Var.set(4, new com.tencent.mm.protobuf.g(pd1Var.toByteArray()));
        qb2.z5 z5Var = new qb2.z5(xa1Var);
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) cgVar.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
        if (vfVar != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(z5Var);
            vfVar.G1(linkedList);
        }
    }
}
