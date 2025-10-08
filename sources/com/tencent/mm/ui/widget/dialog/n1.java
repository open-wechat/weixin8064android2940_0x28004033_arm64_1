package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import dz0.m6;

/* loaded from: classes9.dex */
public class n1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f198521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f198522e;

    public n1(r1 r1Var, u1 u1Var) {
        this.f198522e = r1Var;
        this.f198521d = u1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u1 u1Var = this.f198521d;
        if (u1Var != null) {
            this.f198522e.getClass();
            ((m6) u1Var).a(true, null);
        }
    }
}
