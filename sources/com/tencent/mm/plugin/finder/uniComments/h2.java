package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.autogen.mmdata.rpt.UniLikeReportStruct;
import wq4.i72;

/* loaded from: classes9.dex */
public final class h2 {
    public h2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(i72 i72Var, long j16, long j17) {
        String string;
        String string2;
        UniLikeReportStruct uniLikeReportStruct = new UniLikeReportStruct();
        uniLikeReportStruct.f58449d = uniLikeReportStruct.b("ContextId", String.valueOf(System.currentTimeMillis()), true);
        long j18 = iv0.m.a().f272600b;
        uniLikeReportStruct.f58459n = j18;
        uniLikeReportStruct.f58460o = j18;
        String strR = null;
        uniLikeReportStruct.f58450e = uniLikeReportStruct.b("SongName", (i72Var == null || (string2 = i72Var.getString(0)) == null) ? null : wk5.i0.r(string2, ",", " ", false), true);
        uniLikeReportStruct.f58451f = uniLikeReportStruct.b("SongId", i72Var != null ? i72Var.getString(5) : null, true);
        uniLikeReportStruct.f58452g = uniLikeReportStruct.b("WebUrl", i72Var != null ? i72Var.getString(4) : null, true);
        uniLikeReportStruct.f58453h = uniLikeReportStruct.b("DataUrl", i72Var != null ? i72Var.getString(2) : null, true);
        if (i72Var != null && (string = i72Var.getString(1)) != null) {
            strR = wk5.i0.r(string, ",", " ", false);
        }
        uniLikeReportStruct.f58464s = uniLikeReportStruct.b("Singer", strR, true);
        uniLikeReportStruct.f58458m = i72Var != null ? i72Var.getInteger(14) / 1000 : 0L;
        uniLikeReportStruct.f58454i = j16;
        uniLikeReportStruct.f58465t = j17;
        uniLikeReportStruct.k();
    }
}
