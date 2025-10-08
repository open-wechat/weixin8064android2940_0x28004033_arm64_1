package g32;

import wq4.kd;
import wq4.oh5;
import wq4.ro0;
import wq4.so0;

/* loaded from: classes2.dex */
public final class k extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String username) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        ro0 ro0Var = new ro0();
        ro0Var.set(2, username);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ro0Var;
        so0 so0Var = new so0();
        so0Var.set(0, new kd());
        kd kdVar = (kd) so0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = so0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderadcommentapply";
        lVar.f66577d = 7212;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        so0 resp = (so0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderAdCommentApply", "onCgiEnd errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
        xp2.d.f425846a.h(i16, i17, str);
    }
}
