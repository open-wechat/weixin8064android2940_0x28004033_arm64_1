package it1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import pp.j;

/* loaded from: classes2.dex */
public final class b extends i {
    public b(String sessionId) {
        o.g(sessionId, "sessionId");
        pp.i iVar = new pp.i();
        iVar.f329303d = sessionId;
        l lVar = new l();
        lVar.f66574a = iVar;
        lVar.f66575b = new j();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getredpacketcoverrecventrance";
        lVar.f66577d = 4074;
        k(lVar.a());
    }
}
