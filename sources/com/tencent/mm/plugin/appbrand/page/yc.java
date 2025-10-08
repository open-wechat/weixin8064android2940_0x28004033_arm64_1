package com.tencent.mm.plugin.appbrand.page;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public class yc extends q9 {

    /* renamed from: e */
    public final /* synthetic */ xc f82195e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(xc xcVar, p5 p5Var) {
        super(p5Var);
        this.f82195e = xcVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.q9
    public void c(String str) {
        if (!this.f82195e.f82164h) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPWebViewRenderEngineLegacyImpl", "[perf] PageFrame[%s] ready cost %dms", str, Long.valueOf(SystemClock.elapsedRealtime() - this.f82195e.f82171r));
        }
        com.tencent.mm.plugin.appbrand.utils.s4.b(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.yc$$a
            @Override // java.lang.Runnable
            public final void run() {
                yc ycVar = this.f82196d;
                if (ycVar.f82195e.f82169p.get()) {
                    return;
                }
                ycVar.f82195e.f82164h = true;
                ycVar.f82195e.v();
            }
        });
    }
}
