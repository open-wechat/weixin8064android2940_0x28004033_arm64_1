package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTrasnferCheckRealNameReportStruct;

/* loaded from: classes10.dex */
public class z0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f148726e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f148727f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f148728g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148729h;

    public z0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var, String str, String str2, String str3) {
        this.f148729h = remittanceBaseUI;
        this.f148725d = q0Var;
        this.f148726e = str;
        this.f148727f = str2;
        this.f148728g = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        RemittanceBaseUI remittanceBaseUI = this.f148729h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "onClick1 realNameCheckMessage %s", remittanceBaseUI.f147834u1);
        WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct = new WCPayTrasnferCheckRealNameReportStruct();
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148725d;
        wCPayTrasnferCheckRealNameReportStruct.f59194f = (int) q0Var.f147672y;
        wCPayTrasnferCheckRealNameReportStruct.p(q0Var.S);
        wCPayTrasnferCheckRealNameReportStruct.f59192d = 9L;
        wCPayTrasnferCheckRealNameReportStruct.k();
        q0Var.R = null;
        remittanceBaseUI.Z6(this.f148726e, this.f148727f, this.f148728g, q0Var);
    }
}
