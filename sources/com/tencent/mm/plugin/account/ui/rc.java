package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;

/* loaded from: classes13.dex */
public class rc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69801d;

    /* renamed from: e */
    public final /* synthetic */ tc f69802e;

    public rc(tc tcVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f69802e = tcVar;
        this.f69801d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        tc tcVar = this.f69802e;
        s1VarD.a(701, tcVar);
        rg0.j1.d().a(252, tcVar);
        qc qcVar = new qc(this);
        com.tencent.mm.modelbase.n1 n1Var = this.f69801d;
        String strT = ((qu0.g) n1Var).T();
        String strS = ((qu0.g) n1Var).S();
        MobileVerifyUI mobileVerifyUI = tcVar.f69839d;
        tcVar.f69841f = new i9(qcVar, strT, strS, mobileVerifyUI.f69223i);
        tcVar.f69841f.b(mobileVerifyUI);
        ThirdAppRegisterStruct thirdAppRegisterStruct = tcVar.f69843h;
        thirdAppRegisterStruct.f58311d = tcVar.f69839d.B;
        thirdAppRegisterStruct.f58312e = 8L;
        thirdAppRegisterStruct.k();
    }
}
