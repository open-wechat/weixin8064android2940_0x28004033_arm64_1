package sn0;

import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes7.dex */
public final class o {

    /* renamed from: a */
    public static final /* synthetic */ o f357610a = new o();

    /* renamed from: b */
    public static final oh5.g f357611b = oh5.h.a(n.f357609d);

    public final boolean a(String tableName) {
        kotlin.jvm.internal.o.g(tableName, "tableName");
        Object value = ((oh5.n) f357611b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return ((r4) value).getBoolean(tableName.concat("_migrated_3"), false);
    }

    public final void b(String tableName, boolean z16, long j16, Long l16, long j17) {
        kotlin.jvm.internal.o.g(tableName, "tableName");
        m2.j("MicroMsg.DBDataClean.IDataCleanService", "setDataCleanResult, tableName " + tableName + ", cleanDone: " + z16 + ", timeCost: " + j16 + ", indexTimeCost: " + l16, null);
        Object value = ((oh5.n) f357611b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((r4) value).putBoolean(tableName.concat("_migrated_3"), z16);
        if (z16) {
            MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
            msgRefactorReportStruct.p("db_dataclean_succeed");
            msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
            msgRefactorReportStruct.r(tableName);
            long j18 = 1000;
            msgRefactorReportStruct.f56381n = (int) (j16 / j18);
            if (l16 != null) {
                l16.longValue();
                msgRefactorReportStruct.f56382o = (int) (l16.longValue() / j18);
            }
            msgRefactorReportStruct.f56383p = (int) j17;
            msgRefactorReportStruct.k();
            return;
        }
        MsgRefactorReportStruct msgRefactorReportStruct2 = new MsgRefactorReportStruct();
        msgRefactorReportStruct2.p("db_dataclean_failed");
        msgRefactorReportStruct2.q(com.tencent.mm.sdk.platformtools.z.f182620e);
        msgRefactorReportStruct2.r(tableName);
        long j19 = 1000;
        msgRefactorReportStruct2.f56381n = (int) (j16 / j19);
        if (l16 != null) {
            l16.longValue();
            msgRefactorReportStruct2.f56382o = (int) (l16.longValue() / j19);
        }
        msgRefactorReportStruct2.f56383p = (int) j17;
        msgRefactorReportStruct2.k();
    }
}
