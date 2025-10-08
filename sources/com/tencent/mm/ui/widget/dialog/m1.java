package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class m1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f198514d;

    public m1(r1 r1Var, t1 t1Var) {
        this.f198514d = t1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t1 t1Var = this.f198514d;
        if (t1Var != null) {
            t1Var.a(true, dialogInterface == null ? null : ((g0) dialogInterface).h());
        }
    }
}
