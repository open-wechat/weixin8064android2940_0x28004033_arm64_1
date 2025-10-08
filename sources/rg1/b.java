package rg1;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.BackUpMigrationOneReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes14.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f345612a = new b();

    public static void c(b bVar, int i16, int i17, String str, Long l16, Long l17, Integer num, Long l18, Long l19, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            str = null;
        }
        if ((i18 & 8) != 0) {
            l16 = null;
        }
        if ((i18 & 16) != 0) {
            l17 = null;
        }
        if ((i18 & 32) != 0) {
            num = null;
        }
        if ((i18 & 64) != 0) {
            l18 = null;
        }
        if ((i18 & 128) != 0) {
            l19 = null;
        }
        bVar.getClass();
        BackUpMigrationOneReportStruct backUpMigrationOneReportStruct = new BackUpMigrationOneReportStruct();
        backUpMigrationOneReportStruct.f52664d = i16;
        backUpMigrationOneReportStruct.f52665e = i17;
        backUpMigrationOneReportStruct.f52666f = num != null ? num.intValue() : 0;
        backUpMigrationOneReportStruct.f52667g = l16 != null ? l16.longValue() : 0L;
        if (str == null) {
            str = "";
        }
        backUpMigrationOneReportStruct.f52669i = backUpMigrationOneReportStruct.b("SessionID", str, true);
        backUpMigrationOneReportStruct.f52668h = l17 != null ? l17.longValue() : 0L;
        backUpMigrationOneReportStruct.f52670j = l18 != null ? l18.longValue() : 0L;
        backUpMigrationOneReportStruct.f52671k = l19 != null ? l19.longValue() : 0L;
        backUpMigrationOneReportStruct.k();
        String strN = backUpMigrationOneReportStruct.n();
        o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.BackUpReportHelper", "report%s %s", 26824, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }

    public final void a(int i16, int i17, String str) {
        c(this, i16, i17, str, null, null, null, null, null, 248, null);
    }

    public final void b(int i16, int i17, String str, Long l16, Long l17, Integer num) {
        c(this, i16, i17, str, l16, l17, num, null, null, 192, null);
    }
}
