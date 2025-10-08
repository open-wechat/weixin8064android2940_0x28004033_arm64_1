package com.tencent.mm.plugin.remittance.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes10.dex */
public final class m2 implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148509a;

    public m2(com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148509a = z0Var;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData data) {
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 5, Integer.valueOf(this.f148509a.f147750a));
    }
}
