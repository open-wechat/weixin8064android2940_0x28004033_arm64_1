package com.tencent.mm.plugin.exdevice.model;

import nt0.ac;

/* loaded from: classes10.dex */
public class b implements ac, com.tencent.mm.modelbase.u0 {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.lang.String, mv1.l] */
    /* JADX WARN: Type inference failed for: r1v30 */
    @Override // nt0.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0(com.tencent.mm.modelbase.p0 r21) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.b.D0(com.tencent.mm.modelbase.p0):void");
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceMessageService", "onScenend, errType = %d, errCode = %d, errMsg = ", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }
}
