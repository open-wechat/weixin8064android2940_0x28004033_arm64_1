package com.tencent.mm.sandbox.monitor;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public abstract class a {
    public static void a() {
        if (a3.q()) {
            m2.j("MicroMsg.CrashSecondReport", "reportWritePreventCrashFile() process:mm", null);
            g0.INSTANCE.idkeyStat(1185L, 31L, 1L, true);
        } else if (a3.s()) {
            m2.j("MicroMsg.CrashSecondReport", "reportWritePreventCrashFile() process:push", null);
            g0.INSTANCE.idkeyStat(1185L, 32L, 1L, true);
        } else {
            m2.j("MicroMsg.CrashSecondReport", "reportWritePreventCrashFile() process:other", null);
            g0.INSTANCE.idkeyStat(1185L, 33L, 1L, true);
        }
    }

    public static void b(String str) {
        m2.j("MicroMsg.CrashSecondReport", "secondReportCrash() process:%s", str);
        if (x8.D0(str, "mm")) {
            g0.INSTANCE.idkeyStat(1185L, 21L, 1L, true);
        } else if (x8.D0(str, FlattProperty.PROC_PUSH)) {
            g0.INSTANCE.idkeyStat(1185L, 22L, 1L, true);
        } else if (x8.D0(str, "other")) {
            g0.INSTANCE.idkeyStat(1185L, 23L, 1L, true);
        }
    }
}
