package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes7.dex */
public class m implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f170447a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f170448b;

    public m(l lVar, View view) {
        this.f170448b = lVar;
        this.f170447a = view;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        int i16 = iTransmitKvData.getInt("can_close");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "receive checkServiceCloseUseCase can_close is : %s", Integer.valueOf(i16));
        if (i16 == 1) {
            l lVar = this.f170448b;
            lVar.getClass();
            com.tencent.mm.plugin.wallet_core.utils.y0.f170970a.c(lVar.f170351d, new l$$b(lVar, this.f170447a));
        }
    }
}
