package pf4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.h1;
import wq4.lk6;
import wq4.mk6;

/* loaded from: classes4.dex */
public final class i extends h1 {
    public i(String guardian, String sessionId, String message) {
        kotlin.jvm.internal.o.g(guardian, "guardian");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(message, "message");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66575b = new mk6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/pa/verifyparent";
        lVar.f66577d = 4815;
        lk6 lk6Var = new lk6();
        lk6Var.f404188d = guardian;
        lk6Var.f404189e = x8.p0(sessionId, 0L);
        lk6Var.f404190f = message;
        lVar.f66574a = lk6Var;
        k(lVar.a());
    }
}
