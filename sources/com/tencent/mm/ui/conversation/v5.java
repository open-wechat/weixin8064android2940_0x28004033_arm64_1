package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x5 f195254d;

    public v5(x5 x5Var) {
        this.f195254d = x5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
        x5 x5Var = this.f195254d;
        b6 b6Var = x5Var.f195291e;
        Activity activity = b6Var.f194581e.f195134o;
        String str = b6Var.f194580d.f396245e;
        ((m70.c) yVar).getClass();
        com.tencent.mm.pluginsdk.model.app.o1.d(activity, str, null, false);
        if (x5Var.f195291e.f194580d.f396257t != 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 50L, 1L, false);
        } else {
            ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
            fy2.f.k(123);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 123L, 1L, false);
        }
        dialogInterface.dismiss();
    }
}
