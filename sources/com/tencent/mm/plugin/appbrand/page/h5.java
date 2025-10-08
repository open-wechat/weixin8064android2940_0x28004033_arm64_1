package com.tencent.mm.plugin.appbrand.page;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class h5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f81606d;

    public h5(j5 j5Var) {
        this.f81606d = j5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (i16 != -1) {
            return;
        }
        k5 k5Var = this.f81606d.f81685d;
        l5 l5Var = k5Var.f81713e;
        String str = k5Var.f81711c;
        qd qdVar = k5Var.f81710b;
        r4 r4Var = k5Var.f81709a;
        int i17 = l5.f81732l1;
        l5Var.o0(str, qdVar, r4Var, true);
    }
}
