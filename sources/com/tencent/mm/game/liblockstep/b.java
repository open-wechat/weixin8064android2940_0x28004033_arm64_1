package com.tencent.mm.game.liblockstep;

import com.tencent.mm.game.liblockstep.LockStepNative;

/* loaded from: classes8.dex */
public class b implements LockStepNative.ILockStepReportListener {

    /* renamed from: a */
    public final /* synthetic */ LockStepNative.ILockStepReportListener f64173a;

    public b(LockStepNative lockStepNative, LockStepNative.ILockStepReportListener iLockStepReportListener) {
        this.f64173a = iLockStepReportListener;
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepReportListener
    public int getNetworkType() {
        return this.f64173a.getNetworkType();
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepReportListener
    public void onIdKeyStat(int[] iArr, int[] iArr2, int[] iArr3) {
        this.f64173a.onIdKeyStat(iArr, iArr2, iArr3);
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepReportListener
    public void onKvStat(int i16, String str) {
        this.f64173a.onKvStat(i16, str);
    }
}
