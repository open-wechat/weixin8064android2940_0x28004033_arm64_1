package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;

/* loaded from: classes13.dex */
public class oc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69742d;

    /* renamed from: e */
    public final /* synthetic */ qu0.g f69743e;

    /* renamed from: f */
    public final /* synthetic */ tc f69744f;

    public oc(tc tcVar, com.tencent.mm.modelbase.n1 n1Var, qu0.g gVar) {
        this.f69744f = tcVar;
        this.f69742d = n1Var;
        this.f69743e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        tc tcVar = this.f69744f;
        s1VarD.a(701, tcVar);
        rg0.j1.d().a(252, tcVar);
        nc ncVar = new nc(this);
        String strT = ((qu0.g) this.f69742d).T();
        String strS = this.f69743e.S();
        MobileVerifyUI mobileVerifyUI = tcVar.f69839d;
        tcVar.f69841f = new i9(ncVar, strT, strS, mobileVerifyUI.f69223i);
        tcVar.f69841f.b(mobileVerifyUI);
        ThirdAppRegisterStruct thirdAppRegisterStruct = tcVar.f69843h;
        thirdAppRegisterStruct.f58311d = tcVar.f69839d.B;
        thirdAppRegisterStruct.f58312e = 8L;
        thirdAppRegisterStruct.k();
    }
}
