package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class q1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f198567d;

    public q1(r1 r1Var, s1 s1Var) {
        this.f198567d = s1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s1 s1Var = this.f198567d;
        if (s1Var != null) {
            s1Var.a(false, null, dialogInterface == null ? false : ((g0) dialogInterface).f198413s.isChecked());
        }
    }
}
