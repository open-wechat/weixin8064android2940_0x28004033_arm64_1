package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class u0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f190220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f190221e;

    public u0(v0 v0Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f190221e = v0Var;
        this.f190220d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f190220d);
        com.tencent.mm.pluginsdk.model.app.l5.da().a(2, this.f190221e);
    }
}
