package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes7.dex */
public class y implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f170767a;

    public y(x xVar) {
        this.f170767a = xVar;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        int i16 = iTransmitKvData.getInt("can_close");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "receive checkServiceCloseUseCase can_close is : %s", Integer.valueOf(i16));
        if (i16 == 1) {
            x xVar = this.f170767a;
            xVar.getClass();
            com.tencent.mm.plugin.wallet_core.utils.y0.f170970a.c(xVar.f170742d, new x$$b(xVar));
        }
    }
}
