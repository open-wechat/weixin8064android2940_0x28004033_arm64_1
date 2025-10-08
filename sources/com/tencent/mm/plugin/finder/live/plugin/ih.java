package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import wq4.gu2;

/* loaded from: classes3.dex */
public final class ih implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kh f107005d;

    public ih(kh khVar) {
        this.f107005d = khVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kh khVar = this.f107005d;
        gu2 gu2Var = ((zd2.c6) khVar.S0().a(zd2.c6.class)).f443654p0;
        if (gu2Var == null) {
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = gu2Var.getString(0);
        w0Var.f275960f = gu2Var.getString(1);
        w0Var.f275967k = 1177;
        w0Var.W = h21.q0.f258334e;
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = khVar.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d4Var.m(context, khVar.S0(), w0Var, true, null);
    }
}
