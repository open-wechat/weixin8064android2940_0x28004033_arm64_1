package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class x4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y4 f94176d;

    public x4(y4 y4Var) {
        this.f94176d = y4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        y4 y4Var = this.f94176d;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(y4Var.f94184d.f93761f, true);
        m14.g.a(37);
        nt0.b2.t0(d3VarN);
        y4Var.f94184d.K.alive();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = y4Var.f94184d.A;
        if (r3Var != null) {
            r3Var.show();
        }
    }
}
