package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public abstract class b9 {
    public static final void a(String str, int i16, int i17, int i18) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13234, String.format("%s,%d,%d,%d,%d", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), 0));
    }

    public static void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactReportLogic", "reportCreateChatroomClick %d %d", 13941, Integer.valueOf(i16));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13941, Integer.valueOf(i16));
    }
}
