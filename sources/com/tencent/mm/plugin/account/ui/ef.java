package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;

/* loaded from: classes13.dex */
public class ef implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qu0.g f69508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69509e;

    public ef(RegByMobileSendSmsUI regByMobileSendSmsUI, qu0.g gVar) {
        this.f69509e = regByMobileSendSmsUI;
        this.f69508d = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        qu0.g gVar = this.f69508d;
        String strT = gVar.T();
        String strS = gVar.S();
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69509e;
        RegByMobileSendSmsUI.K6(regByMobileSendSmsUI, strT, strS);
        ThirdAppRegisterStruct thirdAppRegisterStruct = regByMobileSendSmsUI.f69294z;
        thirdAppRegisterStruct.f58311d = regByMobileSendSmsUI.f69293y;
        thirdAppRegisterStruct.f58312e = 8L;
        thirdAppRegisterStruct.k();
    }
}
