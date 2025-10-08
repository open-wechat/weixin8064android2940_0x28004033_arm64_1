package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class z5 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ a6 f195353d;

    public z5(a6 a6Var) {
        this.f195353d = a6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).lb(this.f195353d.f194534d.f194580d.f396256s);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 29L, 1L, false);
    }
}
