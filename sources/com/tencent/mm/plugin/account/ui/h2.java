package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class h2 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.e4 f69574d;

    /* renamed from: e */
    public final /* synthetic */ rz0.g1 f69575e;

    public h2(InviteMMFBFriendsUI inviteMMFBFriendsUI, com.tencent.mm.sdk.platformtools.e4 e4Var, rz0.g1 g1Var) {
        this.f69574d = e4Var;
        this.f69575e = g1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f69574d.d();
        rg0.j1.d().d(this.f69575e);
    }
}
