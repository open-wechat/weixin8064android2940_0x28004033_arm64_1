package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f170226d;

    public f(k kVar) {
        this.f170226d = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        yt.v2 v2Var = (yt.v2) bv4.n0.c(yt.v2.class);
        k kVar = this.f170226d;
        String strH1 = kVar.f170332e.h1();
        ((xt.q) v2Var).getClass();
        vj.o oVarB = bu0.z.b(strH1);
        ((xt.e) ((yt.m2) bv4.n0.c(yt.m2.class))).aa(oVarB, (Activity) kVar.f170331d, kVar.f170332e, false);
        kVar.g();
        kVar.d();
        kVar.e(null);
        kVar.a(10);
    }
}
