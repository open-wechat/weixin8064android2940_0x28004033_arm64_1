package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class l3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.i1 f189703d;

    public l3(rn0.i1 i1Var) {
        this.f189703d = i1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rn0.i1 i1Var = this.f189703d;
        if (i1Var == null || !i1Var.w1()) {
            return;
        }
        cp3.g.a().b();
    }
}
