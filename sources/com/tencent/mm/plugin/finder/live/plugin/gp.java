package com.tencent.mm.plugin.finder.live.plugin;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class gp implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106785d;

    public gp(nr nrVar) {
        this.f106785d = nrVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        oh5.f0 f0Var;
        nr nrVar = this.f106785d;
        String str = nrVar.f107620s1;
        if (str != null) {
            if (kotlin.jvm.internal.o.b(str, "notify@all")) {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((yc2.p0) mVarC).ob(1, null, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                ((yc2.p0) mVarC2).ob(2, ph5.b0.c(str), null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            ((yc2.p0) mVarC3).ob(0, null, null);
        }
        nrVar.f107620s1 = null;
        nrVar.f107632y.postDelayed(new fp(nrVar), 200L);
    }
}
