package com.tencent.mm.plugin.appbrand.service;

/* loaded from: classes8.dex */
public class l implements jh0.j {
    public l(j jVar) {
    }

    @Override // jh0.j
    public void idKeyReport(int i16, int i17, int i18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(i16, i17, i18);
    }

    @Override // jh0.j
    public void kvReport(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i16, str);
    }
}
