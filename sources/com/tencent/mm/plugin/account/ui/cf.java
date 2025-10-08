package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;

/* loaded from: classes13.dex */
public class cf implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qu0.g f69461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69462e;

    public cf(RegByMobileSendSmsUI regByMobileSendSmsUI, qu0.g gVar) {
        this.f69462e = regByMobileSendSmsUI;
        this.f69461d = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69462e;
        s1VarD.a(701, regByMobileSendSmsUI);
        rg0.j1.d().a(252, regByMobileSendSmsUI);
        qu0.g gVar = this.f69461d;
        RegByMobileSendSmsUI.K6(regByMobileSendSmsUI, gVar.T(), gVar.S());
        ThirdAppRegisterStruct thirdAppRegisterStruct = regByMobileSendSmsUI.f69294z;
        thirdAppRegisterStruct.f58311d = regByMobileSendSmsUI.f69293y;
        thirdAppRegisterStruct.f58312e = 8L;
        thirdAppRegisterStruct.k();
    }
}
