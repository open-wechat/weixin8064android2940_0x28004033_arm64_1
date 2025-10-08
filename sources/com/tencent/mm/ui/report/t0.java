package com.tencent.mm.ui.report;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes15.dex */
public final /* synthetic */ class t0 extends kotlin.jvm.internal.m implements di5.l {
    public t0(Object obj) {
        super(1, obj, y.class, "reportMidPageDownload", "reportMidPageDownload(Lcom/tencent/mm/ui/report/FilePreviewReporter$FilePreviewReportParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k p06 = (k) obj;
        o.g(p06, "p0");
        y yVar = (y) this.receiver;
        yVar.getClass();
        if (p06.f196534j) {
            HashMap mapB = yVar.b(p06);
            m2.j("MicroMsg.File.FilePreviewReporter", "reportMidPageDownloadExp " + mapB, null);
            v vVarA = yVar.a();
            if (vVarA != null) {
                ((kq1.a) vVarA).yc("mid_page_download_button", "view_exp", mapB, 36223);
            }
        } else {
            HashMap mapB2 = yVar.b(p06);
            m2.j("MicroMsg.File.FilePreviewReporter", "reportMidPageDownloadClick " + mapB2, null);
            mapB2.put("mid_page_click_type", Integer.valueOf(p06.f196530f.f196507d));
            v vVarA2 = yVar.a();
            if (vVarA2 != null) {
                ((kq1.a) vVarA2).yc("mid_page_download_button", "view_clk", mapB2, 36223);
            }
        }
        return oh5.f0.f319900a;
    }
}
