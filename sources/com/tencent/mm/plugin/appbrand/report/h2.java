package com.tencent.mm.plugin.appbrand.report;

/* loaded from: classes8.dex */
public abstract class h2 extends gt4.c {
    @Override // gt4.c
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoggerState", getName() + " [ENTERING]", null);
    }

    @Override // gt4.c
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoggerState", getName() + " [EXITING]", null);
    }
}
