package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f82292d;

    public w(y yVar, int i16) {
        this.f82292d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f82292d;
        int i17 = i16 != 5 ? i16 != 10 ? i16 != 15 ? i16 != 40 ? i16 != 60 ? i16 != 80 ? 99 : 2 : 3 : 4 : 6 : 7 : 8;
        g0 g0Var = g0.INSTANCE;
        g0Var.y(1312, i17);
        g0Var.y(1312, 1);
    }
}
