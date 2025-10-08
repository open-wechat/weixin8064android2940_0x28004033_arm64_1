package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class n3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.i1 f189775d;

    public n3(rn0.i1 i1Var) {
        this.f189775d = i1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rn0.i1 i1Var = this.f189775d;
        if (i1Var != null) {
            i1Var.o6(rn0.h1.trans);
        }
    }
}
