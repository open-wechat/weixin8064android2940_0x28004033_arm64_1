package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f198509d;

    public l1(r1 r1Var, t1 t1Var) {
        this.f198509d = t1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t1 t1Var = this.f198509d;
        if (t1Var != null) {
            t1Var.a(false, null);
        }
    }
}
