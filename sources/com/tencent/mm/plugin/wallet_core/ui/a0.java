package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f170099d;

    public a0(x xVar) {
        this.f170099d = xVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        yt.v2 v2Var = (yt.v2) bv4.n0.c(yt.v2.class);
        x xVar = this.f170099d;
        String strH1 = xVar.f170743e.h1();
        ((xt.q) v2Var).getClass();
        vj.o oVarB = bu0.z.b(strH1);
        ((xt.e) ((yt.m2) bv4.n0.c(yt.m2.class))).aa(oVarB, (Activity) xVar.f170742d, xVar.f170743e, false);
        xVar.d();
    }
}
