package com.tencent.mm.ui.report;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes15.dex */
public final /* synthetic */ class v0 extends kotlin.jvm.internal.m implements di5.l {
    public v0(Object obj) {
        super(1, obj, y.class, "reportClickedToOpenFile", "reportClickedToOpenFile(Lcom/tencent/mm/ui/report/FilePreviewReporter$FilePreviewReportParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k p06 = (k) obj;
        o.g(p06, "p0");
        y yVar = (y) this.receiver;
        yVar.getClass();
        HashMap mapB = yVar.b(p06);
        mapB.put("click_open_method", Integer.valueOf(p06.f196532h.f196493d));
        mapB.put("is_normal_render", Integer.valueOf(p06.f196531g.f196519d));
        m2.j("MicroMsg.File.FilePreviewReporter", "reportClickedToOpenFile " + mapB, null);
        v vVarA = yVar.a();
        if (vVarA != null) {
            ((kq1.a) vVarA).lc("click_open_file", mapB, 36223);
        }
        return oh5.f0.f319900a;
    }
}
