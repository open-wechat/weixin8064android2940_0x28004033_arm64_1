package y62;

import java.util.LinkedList;
import wq4.kd1;
import wq4.x42;
import wq4.xa1;
import wq4.y42;

/* loaded from: classes3.dex */
public final class r2 extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ s2 f431587b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(s2 s2Var, Class cls) {
        super(cls);
        this.f431587b = s2Var;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f431587b.f431667m, "[polling] failed. retCode = " + i16 + ", errMsg = " + errMsg, null);
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        y42 result = (y42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        s2 s2Var = this.f431587b;
        com.tencent.mm.sdk.platformtools.m2.j(s2Var.f431667m, "onPollingSuccess info: " + ah0.b0.g(result), null);
        qb2.p9 p9Var = qb2.nc.f334695h;
        x42 x42Var = new x42();
        x42Var.set(0, result.getByteString(1));
        p9Var.h(41, x42Var);
        kd1 kd1Var = (kd1) result.getCustom(0);
        if (kd1Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(s2Var.f431667m, "insert notification", null);
        LinkedList linkedList = new LinkedList();
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 20111);
        xa1Var.set(4, j42.b.a(kd1Var));
        qb2.a7 a7Var = new qb2.a7(xa1Var);
        a7Var.f334156b = result.getInteger(2);
        linkedList.add(a7Var);
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) s2Var.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
        if (vfVar != null) {
            vfVar.G1(linkedList);
        }
    }
}
