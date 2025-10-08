package com.tencent.mm.plugin.appbrand.utils;

import android.os.Message;

/* loaded from: classes8.dex */
public final class c1 extends com.tencent.mm.plugin.appbrand.report.h2 {

    /* renamed from: d */
    public final /* synthetic */ e1 f85160d;

    public c1(e1 e1Var, b1 b1Var) {
        this.f85160d = e1Var;
    }

    @Override // gt4.c
    public boolean c(Message message) {
        if (2 != message.what) {
            return false;
        }
        e1 e1Var = this.f85160d;
        e1Var.p(e1Var.f85176g);
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return this.f85160d.f85178i + "|StateExecuting";
    }
}
