package u70;

import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkChattingTimeLimit;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkCount;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkProfileExposeLimit;
import r53.c4;
import r53.y3;
import wq4.j80;
import wq4.uc4;

/* loaded from: classes.dex */
public final class n0 implements y3, c4 {
    @Override // r53.y3
    public void R(com.tencent.mm.storage.d3 d3Var, com.tencent.mm.storage.d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.y3
    public void X(com.tencent.mm.storage.d3 d3Var, com.tencent.mm.storage.d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.z2
    public void f(com.tencent.mm.storage.d3 d3Var) {
    }

    @Override // r53.y3
    public void j0(com.tencent.mm.storage.d3 d3Var, j80 j80Var) {
        String strH1 = d3Var != null ? d3Var.h1() : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkContactAssemblerImpl", "del contact, talker: " + strH1, null);
        if (strH1 != null) {
            f0 f0Var = f0.f370466a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkCache", "clearTalkerRemarkData talker: ".concat(strH1), null);
            f0Var.h(strH1);
            f0Var.f().remove(strH1);
            e1 e1Var = e1.f370457a;
            e1.f370458b.clear();
            f0Var.h(strH1);
        }
    }

    @Override // r53.z2
    public void p(com.tencent.mm.storage.d3 d3Var) {
        int iC = qy1.d.g().c(new RepairerConfigRecommendRemarkProfileExposeLimit());
        int iC2 = qy1.d.g().c(new RepairerConfigRecommendRemarkCount());
        long jC = qy1.d.g().c(new RepairerConfigRecommendRemarkChattingTimeLimit()) * 60 * 1000;
        StringBuilder sb6 = new StringBuilder("beforeAddContact() called with: newContact = ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        sb6.append(" profileExposeMaxTime:");
        sb6.append(iC);
        sb6.append(" limitDetectMsgCount:");
        sb6.append(iC2);
        sb6.append(" msgDetectTimeLimit:");
        sb6.append(jC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkContactAssemblerImpl", sb6.toString(), null);
    }

    @Override // r53.z2
    public void r(com.tencent.mm.storage.d3 d3Var) {
    }

    @Override // r53.z2
    public void v(com.tencent.mm.storage.d3 d3Var) {
    }
}
