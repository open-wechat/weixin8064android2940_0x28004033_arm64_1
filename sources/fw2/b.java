package fw2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import ew2.g;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends i {
    public b(LinkedList sessionIdList) {
        o.g(sessionIdList, "sessionIdList");
        ew2.f fVar = new ew2.f();
        l lVar = new l();
        fVar.f224375d = sessionIdList;
        lVar.f66574a = fVar;
        lVar.f66575b = new g();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatsessiondata";
        lVar.f66577d = 1910;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiGetChatSessionData", "onCgiBack, errType = " + i16 + ", errCode = " + i17, null);
    }
}
