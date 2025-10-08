package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTrasnferCheckRealNameReportStruct;

/* loaded from: classes10.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148307d;

    public a1(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148307d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "onClick1", null);
        WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct = new WCPayTrasnferCheckRealNameReportStruct();
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148307d;
        wCPayTrasnferCheckRealNameReportStruct.f59194f = (int) q0Var.f147672y;
        wCPayTrasnferCheckRealNameReportStruct.p(q0Var.S);
        wCPayTrasnferCheckRealNameReportStruct.f59192d = 8L;
        wCPayTrasnferCheckRealNameReportStruct.k();
    }
}
