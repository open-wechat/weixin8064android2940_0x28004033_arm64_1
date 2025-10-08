package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class rk implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.q2 f188055d;

    public rk(mk mkVar, com.tencent.mm.pluginsdk.model.q2 q2Var) {
        this.f188055d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.pluginsdk.model.q2 q2Var = this.f188055d;
        q2Var.f179136t = true;
        q2Var.interrupt();
    }
}
