package bm3;

import kotlin.jvm.internal.o;
import yq4.a1;
import yq4.w0;
import yq4.z0;

/* loaded from: classes4.dex */
public final class j extends com.tencent.mm.modelbase.i {
    public j(String queryContent, int i16, String sessionId, long j16, int i17) {
        o.g(queryContent, "queryContent");
        o.g(sessionId, "sessionId");
        z0 z0Var = new z0();
        z0Var.f438836d = queryContent;
        z0Var.f438837e = i16;
        z0Var.f438838f = sessionId;
        z0Var.f438839g = j16;
        w0 w0Var = new w0();
        w0Var.f438821d = i17;
        z0Var.f438840h = new com.tencent.mm.protobuf.g(w0Var.toByteArray());
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = z0Var;
        lVar.f66575b = new a1();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchringback";
        lVar.f66577d = 6442;
        k(lVar.a());
    }
}
