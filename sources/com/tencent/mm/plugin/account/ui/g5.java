package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f69551d;

    public g5(i5 i5Var) {
        this.f69551d = i5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        i5 i5Var = this.f69551d;
        s1VarD.a(145, i5Var.f69598d);
        qu0.g gVar = new qu0.g(i5Var.f69598d.f69094i, 16, "", 0, "");
        rg0.j1.d().g(gVar);
        LoginIndepPass loginIndepPass = i5Var.f69598d;
        loginIndepPass.f69097o = tw4.e1.P(loginIndepPass, loginIndepPass.getString(R.string.yv), i5Var.f69598d.getString(R.string.vx), true, true, new f5(this, gVar));
    }
}
