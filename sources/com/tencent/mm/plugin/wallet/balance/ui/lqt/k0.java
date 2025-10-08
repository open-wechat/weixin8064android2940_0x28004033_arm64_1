package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes10.dex */
public class k0 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ l0 f168213a;

    public k0(l0 l0Var) {
        this.f168213a = l0Var;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        this.f168213a.f168234g.Q6(0, true);
    }
}
