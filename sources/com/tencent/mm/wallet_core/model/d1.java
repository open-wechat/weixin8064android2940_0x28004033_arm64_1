package com.tencent.mm.wallet_core.model;

import android.os.Bundle;

/* loaded from: classes10.dex */
public abstract class d1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {
    private Bundle mBundle;
    private long mRequestTime;
    private int mCmdId = 0;
    private String mProcessName = "";
    public long sessionId = 0;
    private int mScene = 0;

    @Override // com.tencent.mm.modelbase.n1
    public int dispatch(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        this.mRequestTime = System.currentTimeMillis();
        ie3.c.a().getClass();
        com.tencent.mm.wallet_core.ui.b0.g(v0Var.getType());
        if (v0Var.getNewDNSBusinessType() == 0) {
            v0Var.setNewDNSBusinessType(2);
        }
        return super.dispatch(sVar, v0Var, l0Var);
    }

    public int getCgicmdForKV() {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:398:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x0583  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r31, int r32, int r33, java.lang.String r34, com.tencent.mm.network.v0 r35, byte[] r36) {
        /*
            Method dump skipped, instructions count: 1480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wallet_core.model.d1.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    public abstract void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16);

    public void setCmdId(int i16) {
        this.mCmdId = i16;
    }

    public void setProcessBundle(Bundle bundle) {
        this.mBundle = bundle;
    }

    public void setProcessName(String str) {
        this.mProcessName = str;
    }

    public void setProcessSessionId(long j16) {
        this.sessionId = j16;
    }

    public void setScene(int i16) {
        this.mScene = i16;
    }
}
