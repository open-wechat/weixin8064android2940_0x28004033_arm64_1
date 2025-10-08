package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes4.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public final void a(boolean z16) {
        m2.j("MicroMsg.CgiGetCardEntranceStyle", "trigger get card entrance: %s", Boolean.valueOf(z16));
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_CARD_ENTRANCE_LAST_TIMESTAMP_LONG_SYNC;
        Object objM = r2VarD.m(y2Var, 0L);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) objM).longValue();
        if (z16 || jCurrentTimeMillis > 86400000) {
            j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis()));
            new n().j().i(l.f281039a);
        }
    }
}
