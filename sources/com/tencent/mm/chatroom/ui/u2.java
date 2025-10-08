package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class u2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f61551d;

    public u2(GroupToolsManagereUI groupToolsManagereUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f61551d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.n1 n1Var = this.f61551d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "dialog onCancel scene:%s", Integer.valueOf(n1Var.getType()));
        rg0.j1.d().d(n1Var);
    }
}
