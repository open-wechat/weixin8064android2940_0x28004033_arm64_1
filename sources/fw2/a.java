package fw2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends i {
    public a(String userName) {
        o.g(userName, "userName");
        l lVar = new l();
        ew2.d dVar = new ew2.d();
        dVar.f224372d = userName;
        lVar.f66574a = dVar;
        lVar.f66575b = new ew2.e();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getblacklist";
        lVar.f66577d = 2982;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiGetBlackList", "onCgiBack, errType = " + i16 + ", errCode = " + i17, null);
    }
}
