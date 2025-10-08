package fw2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import ew2.p;
import ew2.q;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class e extends i {
    public e(String userName, boolean z16, boolean z17) {
        o.g(userName, "userName");
        l lVar = new l();
        p pVar = new p();
        ew2.a aVar = new ew2.a();
        aVar.f224360d = userName;
        aVar.f224361e = z16;
        pVar.f224397d = aVar;
        pVar.f224398e = z17;
        lVar.f66574a = pVar;
        lVar.f66575b = new q();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/setblacklist";
        lVar.f66577d = 1102;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiSetBlackList", "onCgiBack, errType = " + i16 + ", errCode = " + i17, null);
    }
}
