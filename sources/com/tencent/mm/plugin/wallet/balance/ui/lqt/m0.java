package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes10.dex */
public class m0 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ n0 f168248a;

    public m0(n0 n0Var) {
        this.f168248a = n0Var;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        this.f168248a.f168262g.Q6(0, true);
    }
}
