package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import dz0.m6;

/* loaded from: classes9.dex */
public class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f198530d;

    public o1(r1 r1Var, u1 u1Var) {
        this.f198530d = u1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u1 u1Var = this.f198530d;
        if (u1Var != null) {
            ((m6) u1Var).a(false, null);
        }
    }
}
