package fn2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import nt0.kc;
import sf2.d3;
import wq4.v72;

/* loaded from: classes14.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final e a(long j16, String mediaId, s64.b taskContext) {
        v72 v72Var;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(taskContext, "taskContext");
        e eVar = new e();
        eVar.f232042a = taskContext.f352266a;
        eVar.f232043b = taskContext.f352267b;
        eVar.f232044c = taskContext.f352268c;
        eVar.f232045d = taskContext.f352269d;
        eVar.f232046e = ah0.v.t(j16);
        String strValueOf = String.valueOf(kc.a());
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        eVar.f232052k = strValueOf;
        long j17 = taskContext.f352270e;
        eVar.f232047f = j17 / 1000;
        eVar.f232048g = j17;
        eVar.f232063v = mediaId;
        eVar.f232064w = kc.a();
        oh5.o oVar = (oh5.o) ((w6) n0.c(w6.class)).Qd().f445045r.get(mediaId);
        if (oVar != null && (v72Var = (v72) oVar.f319915d) != null) {
            String string = v72Var.getString(15);
            if (string == null) {
                string = "";
            }
            eVar.U = string;
        }
        return eVar;
    }

    public final void b(e eVar, d3 d3Var) {
        eVar.f232049h = d3Var.field_totalSize;
        String str = d3Var.field_fileFormat;
        if (str == null) {
            str = "";
        }
        eVar.f232050i = str;
        try {
            eVar.f232054m = ((d2) ((pa) n0.c(pa.class))).Na();
        } catch (Throwable th6) {
            m2.s("FinderNetworkFlowReport", "generateClientStatus e:" + th6, null);
        }
    }

    public final void c(e downloadReportData, d3 d3Var) {
        kotlin.jvm.internal.o.g(downloadReportData, "downloadReportData");
        if (d3Var == null) {
            m2.s("FinderNetworkFlowReport", downloadReportData.Q + " updateFromMediaCacheOnStart return for " + d3Var, null);
            return;
        }
        downloadReportData.F = d3Var.field_cacheSize;
        String strValueOf = String.valueOf(kc.a());
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        downloadReportData.f232052k = strValueOf;
        b(downloadReportData, d3Var);
    }

    public final void d(e downloadReportData, d3 d3Var) {
        kotlin.jvm.internal.o.g(downloadReportData, "downloadReportData");
        if (d3Var == null) {
            m2.s("FinderNetworkFlowReport", downloadReportData.Q + " updateFromMediaCacheOnStop return for " + d3Var, null);
            return;
        }
        if (downloadReportData.K) {
            m2.j("FinderNetworkFlowReport", "updateFromMediaCacheOnStop return for result item:" + downloadReportData, null);
            return;
        }
        downloadReportData.G = d3Var.field_cacheSize;
        String strValueOf = String.valueOf(kc.a());
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        downloadReportData.f232053l = strValueOf;
        downloadReportData.f232051j = downloadReportData.G - downloadReportData.F;
        downloadReportData.f232065x = kc.a();
        b(downloadReportData, d3Var);
    }

    public final void e(e downloadReportData, dm.g result) {
        kotlin.jvm.internal.o.g(downloadReportData, "downloadReportData");
        kotlin.jvm.internal.o.g(result, "result");
        downloadReportData.f232049h = result.field_fileLength;
        String field_videoFlag = result.field_videoFlag;
        kotlin.jvm.internal.o.f(field_videoFlag, "field_videoFlag");
        downloadReportData.f232050i = field_videoFlag;
        downloadReportData.f232051j = result.field_recvedBytes;
        String strValueOf = String.valueOf(result.field_startTime);
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        downloadReportData.f232052k = strValueOf;
        String strValueOf2 = String.valueOf(result.field_endTime);
        kotlin.jvm.internal.o.g(strValueOf2, "<set-?>");
        downloadReportData.f232053l = strValueOf2;
        downloadReportData.f232054m = result.f214928f;
        downloadReportData.K = true;
        downloadReportData.f232065x = kc.a();
        String profile = result.f214935m;
        kotlin.jvm.internal.o.f(profile, "profile");
        downloadReportData.T = wk5.i0.r(profile, ",", ";", false);
    }
}
