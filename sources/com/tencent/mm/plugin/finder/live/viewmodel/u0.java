package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.DialogInterface;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class u0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f110977d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110978e;

    /* renamed from: f */
    public final /* synthetic */ zw2 f110979f;

    public u0(a1 a1Var, kotlin.jvm.internal.c0 c0Var, zw2 zw2Var) {
        this.f110977d = a1Var;
        this.f110978e = c0Var;
        this.f110979f = zw2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        a1 a1Var = this.f110977d;
        com.tencent.mm.sdk.platformtools.m2.j(a1Var.f110460d, "dialog ok isInstall:" + this.f110978e.f292771d, null);
        com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
        Activity context = a1Var.getContext();
        String string = this.f110979f.getString(3);
        if (string == null) {
            string = "";
        }
        b3Var.c(context, string);
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(8);
        }
    }
}
