package com.tencent.mm.plugin.finder.live.plugin;

import android.content.DialogInterface;
import wq4.kg1;

/* loaded from: classes3.dex */
public final class uq implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f108588d;

    public uq(nr nrVar) {
        this.f108588d = nrVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        String string;
        oh5.f0 f0Var;
        nr nrVar = this.f108588d;
        kg1 kg1Var = (kg1) ((zd2.e0) nrVar.P0(zd2.e0.class)).f443734m.getValue();
        if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
            string = "";
        }
        String str = nrVar.f107620s1;
        if (str != null) {
            if (kotlin.jvm.internal.o.b(str, "notify@all")) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).ob(1, null, string);
            } else {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).ob(2, ph5.b0.c(str), string);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).ob(0, null, string);
        }
        nrVar.f107620s1 = null;
        nrVar.f107632y.postDelayed(new tq(nrVar), 200L);
    }
}
