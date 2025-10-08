package com.tencent.mm.pluginsdk.model.app;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.plugin.account.ui.rh;

/* loaded from: classes9.dex */
public class m3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f178741d;

    public m3(n3 n3Var) {
        this.f178741d = n3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LoadAppInfoAfterLogin", "do init canceled", null);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        n3 n3Var = this.f178741d;
        n3Var.getClass();
        s1VarD.getClass();
        qd3.p.fa().a(7, n3Var);
        ds.o0 o0Var = n3Var.f178748d;
        if (o0Var != null) {
            SimpleLoginUI simpleLoginUI = ((rh) o0Var).f69807a.f69823a;
            int i16 = SimpleLoginUI.f69351w;
            simpleLoginUI.N6(-1);
        }
    }
}
