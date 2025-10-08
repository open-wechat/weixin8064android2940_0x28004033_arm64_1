package nt0;

import java.util.Map;

/* loaded from: classes4.dex */
public class gc implements com.tencent.mm.modelbase.i1 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
    }

    @Override // com.tencent.mm.modelbase.t0
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 p0Var) {
        int iIntValue;
        int iIntValue2;
        com.tencent.mm.storage.r2 r2VarQ;
        wq4.b4 b4Var = p0Var.f66635a;
        if (b4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysNoticeMsgExtension", "onPreAddMessage cmdAM is null", null);
            return null;
        }
        try {
            Map mapC = com.tencent.mm.sdk.platformtools.da.c("<root>" + b4Var.f395287h + "</root>", "root", null);
            iIntValue = Integer.valueOf((String) mapC.get(".root.newcount")).intValue();
            iIntValue2 = Integer.valueOf((String) mapC.get(".root.version")).intValue();
            r2VarQ = n8.b().q();
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysNoticeMsgExtension", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        if (iIntValue2 == com.tencent.mm.sdk.platformtools.x8.q1((Integer) r2VarQ.l(12305, null))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysNoticeMsgExtension", "ignore new sys notice count, same version", null);
            return null;
        }
        r2VarQ.w(12304, Integer.valueOf(iIntValue));
        r2VarQ.w(12305, Integer.valueOf(iIntValue2));
        return null;
    }
}
