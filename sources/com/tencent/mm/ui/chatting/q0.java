package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class q0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ r0 f190057d;

    public q0(r0 r0Var) {
        this.f190057d = r0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().s(i51.c.CTRL_INDEX, this.f190057d.f190079b);
    }
}
