package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class kg implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mg f187663d;

    public kg(mg mgVar) {
        this.f187663d = mgVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f187663d.f187787f;
        if (g0Var != null) {
            g0Var.dismiss();
        }
    }
}
