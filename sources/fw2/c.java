package fw2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import ew2.h;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class c extends i {
    public c(String str, String toUserName, int i16, g gVar) {
        o.g(toUserName, "toUserName");
        l lVar = new l();
        h hVar = new h();
        hVar.f224377d = str;
        hVar.f224378e = toUserName;
        hVar.f224379f = i16;
        hVar.f224380g = gVar;
        lVar.f66574a = hVar;
        lVar.f66575b = new ew2.i();
        m2.j("MicroMsg.CgiGetChatSessionId", "fromUserName[" + hVar.f224377d + "], toUserName[" + hVar.f224378e + "], scene[" + hVar.f224379f + "], extInfo[" + hVar.f224380g + ']', null);
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatsessionid";
        lVar.f66577d = 1103;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiGetChatSessionId", "onCgiBack, errType = " + i16 + ", errMsg = " + str, null);
    }
}
