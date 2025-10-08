package fw2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import ew2.r;
import ew2.s;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f extends i {
    public f(String sessionId, long j16, boolean z16) {
        o.g(sessionId, "sessionId");
        l lVar = new l();
        r rVar = new r();
        rVar.f224399d = sessionId;
        rVar.f224400e = j16;
        rVar.f224401f = z16;
        lVar.f66574a = rVar;
        lVar.f66575b = new s();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/setchatsessiondata";
        lVar.f66577d = 1910;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiSetChatSessionData", "onCgiBack, errType = " + i16 + ", errMsg = " + str, null);
    }
}
