package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f170108d;

    public b(c cVar) {
        this.f170108d = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        yt.v2 v2Var = (yt.v2) bv4.n0.c(yt.v2.class);
        c cVar = this.f170108d;
        String strH1 = cVar.f170125e.h1();
        ((xt.q) v2Var).getClass();
        vj.o oVarB = bu0.z.b(strH1);
        ((xt.e) ((yt.m2) bv4.n0.c(yt.m2.class))).aa(oVarB, (Activity) cVar.f170124d, cVar.f170125e, false);
        cVar.a();
    }
}
