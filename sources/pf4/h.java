package pf4;

import com.tencent.mm.wallet_core.model.h1;
import wq4.p75;
import wq4.q75;

/* loaded from: classes4.dex */
public final class h extends h1 {
    public h(String guardian, String sessionId, String message) {
        kotlin.jvm.internal.o.g(guardian, "guardian");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(message, "message");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66575b = new q75();
        lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/realnameverifyguardian";
        lVar.f66577d = 4877;
        p75 p75Var = new p75();
        p75Var.f407166d = guardian;
        p75Var.f407167e = sessionId;
        p75Var.f407168f = message;
        lVar.f66574a = p75Var;
        k(lVar.a());
    }
}
