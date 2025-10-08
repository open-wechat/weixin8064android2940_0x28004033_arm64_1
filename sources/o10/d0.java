package o10;

import com.tencent.mm.autogen.mmdata.rpt.SearchStaytimeReportStruct;
import mh4.e3;
import rd5.t0;

@cv4.b
/* loaded from: classes9.dex */
public class d0 extends bv4.w implements q10.t {
    public void aa(final String str, final String str2, final String str3, final String str4, final int i16, final String str5, final long j16, final long j17, final String str6, final int i17) {
        ((t0) t0.f344539d).g(new Runnable() { // from class: o10.d0$$a
            @Override // java.lang.Runnable
            public final void run() {
                SearchStaytimeReportStruct searchStaytimeReportStruct = new SearchStaytimeReportStruct();
                searchStaytimeReportStruct.f57238d = searchStaytimeReportStruct.b("Query", str, true);
                searchStaytimeReportStruct.f57247m = searchStaytimeReportStruct.b("SessionID", str2, true);
                searchStaytimeReportStruct.f57239e = searchStaytimeReportStruct.b("SearchId", str3, true);
                searchStaytimeReportStruct.f57240f = i16;
                searchStaytimeReportStruct.f57241g = searchStaytimeReportStruct.b("ParentSearchId", str6, true);
                searchStaytimeReportStruct.f57248n = searchStaytimeReportStruct.b("RequestId", str4, true);
                searchStaytimeReportStruct.f57242h = j16;
                searchStaytimeReportStruct.f57243i = i17;
                searchStaytimeReportStruct.f57244j = System.currentTimeMillis();
                searchStaytimeReportStruct.f57245k = searchStaytimeReportStruct.b("ExtInfo", str5, true);
                searchStaytimeReportStruct.f57246l = j17;
                searchStaytimeReportStruct.k();
                e3.m(searchStaytimeReportStruct);
            }
        });
    }
}
