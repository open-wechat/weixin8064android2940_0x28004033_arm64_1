package com.tencent.mm.plugin.remittance.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.autogen.events.RemittanceRefuseEvent;
import dl.tq;
import wq4.a20;

/* loaded from: classes10.dex */
public class b5 implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148324a;

    public b5(RemittanceDetailUI remittanceDetailUI) {
        this.f148324a = remittanceDetailUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        boolean bool = iTransmitKvData.getBool("back_from_webview_or_tinyapp");
        RemittanceDetailUI remittanceDetailUI = this.f148324a;
        if (bool) {
            remittanceDetailUI.T6(0);
            return;
        }
        if (!iTransmitKvData.getBool("has_cmd_info")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "has_cmd_info is no", null);
            return;
        }
        byte[] binary = iTransmitKvData.getBinary("cmd_info");
        a20 a20Var = new a20();
        try {
            a20Var.parseFrom(binary);
            if (a20Var.f394370d == 6) {
                RemittanceRefuseEvent remittanceRefuseEvent = new RemittanceRefuseEvent();
                tq tqVar = remittanceRefuseEvent.f52024g;
                tqVar.f214175a = remittanceDetailUI.U1.getString(oa.b.TRANSACTION_ID);
                tqVar.f214176b = remittanceDetailUI.U1.getString("transfer_id");
                tqVar.f214177c = remittanceDetailUI.U1.getInt("total_fee");
                tqVar.f214178d = remittanceDetailUI.U1.getString("sender_name");
                remittanceDetailUI.Y1.callback(remittanceRefuseEvent);
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "cmdInfo parse failed", null);
        }
    }
}
