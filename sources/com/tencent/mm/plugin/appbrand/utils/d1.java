package com.tencent.mm.plugin.appbrand.utils;

import android.os.Message;

/* loaded from: classes8.dex */
public final class d1 extends com.tencent.mm.plugin.appbrand.report.h2 {

    /* renamed from: d */
    public final /* synthetic */ e1 f85168d;

    public d1(e1 e1Var, b1 b1Var) {
        this.f85168d = e1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.h2, gt4.c
    public void a() {
        super.a();
        e1.r(this.f85168d);
    }

    @Override // gt4.c
    public boolean c(Message message) {
        int i16 = message.what;
        if (1 != i16 && 2 != i16) {
            return false;
        }
        e1.r(this.f85168d);
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return this.f85168d.f85178i + "|StateIdle";
    }
}
