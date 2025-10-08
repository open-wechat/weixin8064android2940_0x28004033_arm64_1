package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.DialogInterface;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class l7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zw2 f110772e;

    public l7(w7 w7Var, zw2 zw2Var) {
        this.f110771d = w7Var;
        this.f110772e = zw2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
        Activity context = this.f110771d.getContext();
        String string = this.f110772e.getString(3);
        if (string == null) {
            string = "";
        }
        b3Var.c(context, string);
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(8);
        }
    }
}
