package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import com.tencent.mm.plugin.performance.watchdogs.ThreadWatchDog;

@cv4.b(dependencies = {c70.h3.class, y0.class})
/* loaded from: classes11.dex */
public class r0 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
        com.tencent.mm.plugin.performance.watchdogs.b0 b0Var = com.tencent.mm.plugin.performance.watchdogs.b0.A;
        com.tencent.mm.plugin.appbrand.report.p0 p0Var = com.tencent.mm.plugin.appbrand.report.p0.f83034a;
        b0Var.n(p0Var);
        ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
        ThreadWatchDog.getDog().setExtraInfoFactory(p0Var);
    }
}
