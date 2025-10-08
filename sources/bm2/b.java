package bm2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import g32.i4;
import kotlin.jvm.internal.o;
import wq4.cs2;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class b extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final fm2.i f16993m;

    public b(String userName, String entity_id, long j16, fm2.i rootComment, boolean z16) {
        o.g(userName, "userName");
        o.g(entity_id, "entity_id");
        o.g(rootComment, "rootComment");
        this.f16993m = rootComment;
        l lVar = new l();
        cs2 cs2Var = new cs2();
        cs2Var.f396738q = userName;
        cs2Var.f396730f = entity_id;
        cs2Var.f396728d = i4.f235504a.a(6953);
        cs2Var.f396732h = j16;
        cs2Var.f396739r = rootComment.f231789d.D0().getLastBuffer();
        cs2Var.f396735n = z16 ? 2 : 1;
        lVar.f66574a = cs2Var;
        lVar.f66575b = new ds2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunigetcomment";
        lVar.f66577d = 6953;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ds2 ds2Var = (ds2) fVar;
        if (i16 == 0 && i17 == 0 && ds2Var != null) {
            fm2.c cVar = this.f16993m.f231789d;
            cVar.D0().setLastBuffer(ds2Var.f397596h);
            cVar.D0().setContinueFlag(ds2Var.f397595g);
            cVar.D0().setUpContinueFlag(ds2Var.f397594f);
        }
    }
}
