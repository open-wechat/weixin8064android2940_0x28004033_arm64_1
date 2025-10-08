package com.tencent.mm.plugin.finder.live.widget;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class d00 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p00 f111516d;

    public d00(p00 p00Var) {
        this.f111516d = p00Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        p00 p00Var = this.f111516d;
        if (p00Var != null) {
            p00Var.a(false);
        }
    }
}
