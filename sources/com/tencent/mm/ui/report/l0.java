package com.tencent.mm.ui.report;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes15.dex */
public final /* synthetic */ class l0 extends kotlin.jvm.internal.m implements di5.l {
    public l0(Object obj) {
        super(1, obj, y.class, "reportBubbleUploadingOrDownloading", "reportBubbleUploadingOrDownloading(Lcom/tencent/mm/ui/report/FilePreviewReporter$FilePreviewReportParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k p06 = (k) obj;
        o.g(p06, "p0");
        y yVar = (y) this.receiver;
        yVar.getClass();
        HashMap mapB = yVar.b(p06);
        mapB.put("bubble_clk_type", Integer.valueOf(p06.f196533i.f196453d));
        m2.j("MicroMsg.File.FilePreviewReporter", "reportBubbleUploadingOrDownloading " + mapB + ", eventId: view_clk", null);
        v vVarA = yVar.a();
        if (vVarA != null) {
            ((kq1.a) vVarA).yc("bubble_download_button", "view_clk", mapB, 36223);
        }
        return oh5.f0.f319900a;
    }
}
