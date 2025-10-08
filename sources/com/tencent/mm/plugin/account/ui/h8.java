package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class h8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.e4 f69580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rz0.g1 f69581e;

    public h8(MMFBFriendUI mMFBFriendUI, com.tencent.mm.sdk.platformtools.e4 e4Var, rz0.g1 g1Var) {
        this.f69580d = e4Var;
        this.f69581e = g1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f69580d.d();
        rg0.j1.d().d(this.f69581e);
    }
}
