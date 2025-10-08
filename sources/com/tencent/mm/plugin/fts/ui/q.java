package com.tencent.mm.plugin.fts.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class q implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ p53.q1 f129834d;

    /* renamed from: e */
    public final /* synthetic */ FTSAddFriendUI f129835e;

    public q(FTSAddFriendUI fTSAddFriendUI, p53.q1 q1Var) {
        this.f129835e = fTSAddFriendUI;
        this.f129834d = q1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f129834d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        FTSAddFriendUI fTSAddFriendUI = this.f129835e;
        s1VarD.s(106, fTSAddFriendUI.U);
        fTSAddFriendUI.V = null;
    }
}
