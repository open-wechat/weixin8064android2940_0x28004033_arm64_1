package fw2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import ew2.j;
import ew2.k;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class d extends i {
    public d(LinkedList userNameList) {
        o.g(userNameList, "userNameList");
        l lVar = new l();
        j jVar = new j();
        jVar.f224383d = userNameList;
        lVar.f66574a = jVar;
        lVar.f66575b = new k();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatuserinfo";
        lVar.f66577d = 1111;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiGetChatUserInfo", "errType = " + i16 + ", errCode = " + i17, null);
    }
}
