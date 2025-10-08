package fy1;

import com.tencent.mm.plugin.expt.hellhound.ext.session.report.HellCommonReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import uw1.l;

/* loaded from: classes8.dex */
public abstract class e {
    public static void a(String str) {
        String strC;
        int i16 = fx1.b.i();
        if (i16 == 0) {
            strC = "-1";
        } else {
            strC = gx1.c.c("mmkv_key_hellSenPageMegRptChe_" + i16);
            if (strC == null || strC.isEmpty()) {
                strC = null;
            }
        }
        String strA = cy1.d.a(strC);
        if (strA != null && !strA.isEmpty()) {
            if (str == null || str.isEmpty()) {
                str = strA;
            } else {
                str = strA + "|" + str;
            }
        }
        if (str != null && !str.isEmpty()) {
            m2.j("HABBYGE-MALI.HellSessionPageMergeReport", "FuzzyMergeReport, reportSessionPageMerge: %s", str);
            HellCommonReportStruct.p(17647, str, 5120);
            l lVar = kw1.f.fa().f294348d;
            lVar.getClass();
            if (kw1.i.h()) {
                if (ym5.l.e(str)) {
                    m2.e("EdgeComputingDataSourceService", "[EdgeComputingDataSourceService] sendSessionPageSingle data or sessionPageID isEmpty!", null);
                } else {
                    kw1.i.a("EdgeComputingDataSourceService", "[EdgeComputingDataSourceService] sendSessionPageMerge data : ".concat(str));
                    lVar.f376452b.post(new uw1.h(lVar, System.currentTimeMillis(), str));
                }
            }
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        int i17 = fx1.b.i();
        if (i17 == 0) {
            return;
        }
        if (strValueOf == null) {
            strValueOf = "";
        }
        try {
            gx1.c.e("mmkv_key_hellSenPageMegRptChe_" + i17, strValueOf);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionReportCache", e16, "HellSessionReportCache.writeBackOfMerge", new Object[0]);
        }
    }
}
