package com.tencent.mm.plugin.remittance.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes10.dex */
public class d0 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ RemittanceAdapterUI f148352a;

    public d0(RemittanceAdapterUI remittanceAdapterUI) {
        this.f148352a = remittanceAdapterUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        if (iTransmitKvData.getBool("is_stop")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "WPHK common route usecase is stop, finish adapter ui", null);
            this.f148352a.finish();
        }
    }
}
