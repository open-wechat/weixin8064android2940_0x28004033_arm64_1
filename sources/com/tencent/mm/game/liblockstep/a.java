package com.tencent.mm.game.liblockstep;

import com.tencent.mm.game.liblockstep.LockStepNative;

/* loaded from: classes8.dex */
public class a implements LockStepNative.ILockStepListener {

    /* renamed from: a */
    public final /* synthetic */ LockStepNative.ILockStepListener f64172a;

    public a(LockStepNative lockStepNative, LockStepNative.ILockStepListener iLockStepListener) {
        this.f64172a = iLockStepListener;
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepListener
    public void onCallBack(long j16, String str) {
        this.f64172a.onCallBack(j16, str);
    }
}
