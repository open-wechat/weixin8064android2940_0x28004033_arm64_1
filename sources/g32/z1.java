package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.ia2;
import wq4.ja2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class z1 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final int f235830t;

    /* renamed from: u, reason: collision with root package name */
    public final long f235831u;

    public z1(int i16, long j16, String str, LinkedList linkedList, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        this.f235830t = i16;
        this.f235831u = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ia2 ia2Var = new ia2();
        lVar.f66574a = ia2Var;
        ia2Var.set(1, Integer.valueOf(i16));
        ia2Var.set(2, str == null ? np2.c.f(al2Var) : str);
        ia2Var.getList(3).add(Long.valueOf(j16));
        ia2Var.set(4, i4.f235504a.b(6205, al2Var));
        if (linkedList != null) {
            ia2Var.set(5, linkedList);
        }
        ja2 ja2Var = new ja2();
        ja2Var.set(0, new kd());
        kd kdVar = (kd) ja2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ja2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermodmentioned";
        lVar.f66577d = 6205;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ja2 resp = (ja2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderModMentioned", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " opType=" + this.f235830t + " objectId=" + this.f235831u + ' ', null);
    }
}
