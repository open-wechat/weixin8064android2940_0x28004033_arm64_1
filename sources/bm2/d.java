package bm2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import kotlin.jvm.internal.o;
import wq4.cs2;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class d extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final fm2.d f16994m;

    public d(String statusOwnerUserName, String entity_id, long j16, fm2.d rootComment, boolean z16) {
        o.g(statusOwnerUserName, "statusOwnerUserName");
        o.g(entity_id, "entity_id");
        o.g(rootComment, "rootComment");
        this.f16994m = rootComment;
        l lVar = new l();
        cs2 cs2Var = new cs2();
        cs2Var.f396738q = statusOwnerUserName;
        cs2Var.f396730f = entity_id;
        cs2Var.f396732h = j16;
        cs2Var.f396739r = rootComment.f231773d.D0().getLastBuffer();
        cs2Var.f396735n = z16 ? 2 : 1;
        lVar.f66574a = cs2Var;
        lVar.f66575b = new ds2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/statusgetcommentlist";
        lVar.f66577d = 7865;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ds2 ds2Var = (ds2) fVar;
        if (i16 == 0 && i17 == 0 && ds2Var != null) {
            fm2.a aVar = this.f16994m.f231773d;
            aVar.D0().setLastBuffer(ds2Var.f397596h);
            aVar.D0().setContinueFlag(ds2Var.f397595g);
            aVar.D0().setUpContinueFlag(ds2Var.f397594f);
        }
    }
}
