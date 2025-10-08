package bm3;

import kotlin.jvm.internal.o;
import yq4.r;

/* loaded from: classes2.dex */
public final class f extends com.tencent.mm.modelbase.i {
    public f(String username, boolean z16) {
        o.g(username, "username");
        yq4.o oVar = new yq4.o();
        oVar.f438792d = username;
        oVar.f438793e = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = oVar;
        lVar.f66575b = new r();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getfriendringback";
        lVar.f66577d = 6619;
        k(lVar.a());
    }
}
