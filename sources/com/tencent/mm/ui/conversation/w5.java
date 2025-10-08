package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class w5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x5 f195270d;

    public w5(x5 x5Var) {
        this.f195270d = x5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        x5 x5Var = this.f195270d;
        if (x5Var.f195291e.f194580d.f396257t != 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 57L, 1L, false);
        } else {
            ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
            fy2.f.k(122);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 122L, 1L, false);
        }
        dialogInterface.dismiss();
        ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).lb(x5Var.f195291e.f194580d.f396256s);
    }
}
