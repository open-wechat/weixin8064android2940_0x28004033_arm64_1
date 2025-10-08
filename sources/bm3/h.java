package bm3;

import android.util.Base64;
import kotlin.jvm.internal.o;
import yq4.x0;
import yq4.y;
import yq4.z;

/* loaded from: classes4.dex */
public final class h extends com.tencent.mm.modelbase.i {
    public h(int i16, int i17, String sessionId, int i18) {
        o.g(sessionId, "sessionId");
        y yVar = new y();
        yVar.f438828f = i16;
        yVar.f438829g = 0;
        yVar.f438826d = i17;
        yVar.f438827e = sessionId;
        x0 x0Var = new x0();
        x0Var.f438825e = i17;
        x0Var.f438824d = i18;
        yVar.f438831i = Base64.encodeToString(x0Var.toByteArray(), 2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = yVar;
        lVar.f66575b = new z();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getrecommendringback";
        lVar.f66577d = 4215;
        k(lVar.a());
    }
}
