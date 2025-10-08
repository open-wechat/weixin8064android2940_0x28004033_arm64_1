package com.tencent.mm.plugin.appbrand;

import android.content.Context;

/* loaded from: classes6.dex */
public class q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean[] f82620d;

    /* renamed from: e */
    public final /* synthetic */ Context f82621e;

    public q(p pVar, boolean[] zArr, Context context) {
        this.f82620d = zArr;
        this.f82621e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.s sVar = (com.tencent.luggage.sdk.processes.s) obj;
        boolean[] zArr = this.f82620d;
        boolean z16 = zArr[0];
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            zArr[0] = true;
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = sVar.f29200a;
            w0Var.f275954c = sVar.f29201b;
            w0Var.f275967k = i51.c.CTRL_INDEX;
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f82621e, w0Var);
        }
        return f0Var;
    }
}
