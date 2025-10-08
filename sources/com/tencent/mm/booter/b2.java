package com.tencent.mm.booter;

/* loaded from: classes.dex */
public class b2 {
    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskLightweightJob", "CrashStatus report: key %s ", Integer.valueOf(i16));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(25L, i16, i17, false);
    }
}
