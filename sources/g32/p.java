package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.sq0;
import wq4.tq0;

/* loaded from: classes.dex */
public final class p extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(LinkedList mentionIdList, int i16, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(mentionIdList, "mentionIdList");
        sq0 sq0Var = new sq0();
        sq0Var.set(1, i4.f235504a.b(8546, al2Var));
        sq0Var.set(2, al2Var != null ? np2.c.f(al2Var) : null);
        sq0Var.set(3, mentionIdList);
        sq0Var.set(4, Integer.valueOf(i16));
        tq0 tq0Var = new tq0();
        tq0Var.set(0, new kd());
        kd kdVar = (kd) tq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = sq0Var;
        lVar.f66575b = tq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbatchgetmentioninfo";
        lVar.f66577d = 8546;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderBatchGetMentionInfo", "init userName = " + sq0Var.getString(2) + ", mentionIdList:" + mentionIdList.size(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        tq0 resp = (tq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderBatchGetMentionInfo", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
