package com.tencent.mm.ui.report;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes15.dex */
public final /* synthetic */ class u0 extends kotlin.jvm.internal.m implements di5.l {
    public u0(Object obj) {
        super(1, obj, y.class, "reportOpenByOtherApp", "reportOpenByOtherApp(Lcom/tencent/mm/ui/report/FilePreviewReporter$FilePreviewReportParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k p06 = (k) obj;
        o.g(p06, "p0");
        y yVar = (y) this.receiver;
        yVar.getClass();
        HashMap mapB = yVar.b(p06);
        String str = p06.f196534j ? "view_exp" : "view_clk";
        m2.j("MicroMsg.File.FilePreviewReporter", "reportOpenByOtherApp " + mapB + " , eventId: " + str, null);
        v vVarA = yVar.a();
        if (vVarA != null) {
            ((kq1.a) vVarA).yc("mid_page_open_with_app_button", str, mapB, 36223);
        }
        return oh5.f0.f319900a;
    }
}
