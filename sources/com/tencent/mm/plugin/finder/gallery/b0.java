package com.tencent.mm.plugin.finder.gallery;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderPickerDataReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes2.dex */
public final class b0 {

    /* renamed from: a */
    public static final b0 f105516a = new b0();

    /* renamed from: b */
    public static String f105517b = "";

    /* renamed from: c */
    public static long f105518c = 0;

    /* renamed from: d */
    public static long f105519d = 0;

    /* renamed from: e */
    public static String f105520e = "";

    public final String a(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 10000 ? "" : "search_icon" : "post_tab" : "like_tab" : "fav_tab" : "rec_tab" : "follow_tab";
    }

    public final long b(int i16) {
        if (i16 == 1) {
            return 1L;
        }
        if (i16 == 2) {
            return 2L;
        }
        if (i16 == 3) {
            return 3L;
        }
        if (i16 == 4) {
            return 4L;
        }
        if (i16 != 5) {
            return i16 != 10000 ? 0L : 6L;
        }
        return 5L;
    }

    public final void c(long j16) {
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(f105517b);
        finderPickerDataReportStruct.f54650e = f105518c;
        finderPickerDataReportStruct.f54651f = 2L;
        finderPickerDataReportStruct.p("prev_done");
        finderPickerDataReportStruct.f54653h = f105519d;
        finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(j16) + "\"}");
        finderPickerDataReportStruct.r(String.valueOf(kc.c()));
        finderPickerDataReportStruct.k();
        h(finderPickerDataReportStruct);
    }

    public final void d(long j16, int i16, int i17, String keyword) {
        kotlin.jvm.internal.o.g(keyword, "keyword");
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(f105517b);
        finderPickerDataReportStruct.f54650e = f105518c;
        finderPickerDataReportStruct.f54651f = 4L;
        finderPickerDataReportStruct.p("feed_exposure");
        finderPickerDataReportStruct.f54653h = b(i16);
        if (i17 > 0) {
            finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(j16) + "\";\"feed_position\":\"" + i17 + "\";\"keyword\":\"" + keyword + "\"}");
        } else {
            finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(j16) + "\"}");
        }
        finderPickerDataReportStruct.r(String.valueOf(kc.c()));
        finderPickerDataReportStruct.k();
        h(finderPickerDataReportStruct);
    }

    public final void e(long j16) {
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(f105517b);
        finderPickerDataReportStruct.f54650e = f105518c;
        finderPickerDataReportStruct.f54651f = 2L;
        finderPickerDataReportStruct.p("prev_return");
        finderPickerDataReportStruct.f54653h = f105519d;
        finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(j16) + "\"}");
        finderPickerDataReportStruct.r(String.valueOf(kc.c()));
        finderPickerDataReportStruct.k();
        h(finderPickerDataReportStruct);
    }

    public final void f(long j16) {
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(f105517b);
        finderPickerDataReportStruct.f54650e = f105518c;
        finderPickerDataReportStruct.f54651f = 2L;
        finderPickerDataReportStruct.p("prev_done");
        finderPickerDataReportStruct.f54653h = 6L;
        finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(j16) + "\";\"keyword\":\"" + f105520e + "\"}");
        finderPickerDataReportStruct.r(String.valueOf(kc.c()));
        finderPickerDataReportStruct.k();
        h(finderPickerDataReportStruct);
    }

    public final void g(long j16) {
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(f105517b);
        finderPickerDataReportStruct.f54650e = f105518c;
        finderPickerDataReportStruct.f54651f = 2L;
        finderPickerDataReportStruct.p("prev_return");
        finderPickerDataReportStruct.f54653h = 6L;
        finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(j16) + "\";\"keyword\":\"" + f105520e + "\"}");
        finderPickerDataReportStruct.r(String.valueOf(kc.c()));
        finderPickerDataReportStruct.k();
        h(finderPickerDataReportStruct);
    }

    public final void h(ql3.a struct) {
        kotlin.jvm.internal.o.g(struct, "struct");
        StringBuilder sb6 = new StringBuilder("report");
        sb6.append(struct.g());
        sb6.append(' ');
        String strN = struct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        sb6.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        m2.j("FinderGalleryReportLogic", sb6.toString(), null);
    }
}
