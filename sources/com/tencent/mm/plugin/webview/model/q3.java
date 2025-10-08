package com.tencent.mm.plugin.webview.model;

import wq4.by6;
import wq4.cy6;

/* loaded from: classes6.dex */
public final class q3 extends com.tencent.mm.modelbase.i {
    public q3(r3 reportInfo) {
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        by6 by6Var = new by6();
        by6Var.f395988d = reportInfo.f173016a;
        by6Var.f395989e = reportInfo.f173017b;
        by6Var.f395990f = reportInfo.f173018c;
        by6Var.f395991g = reportInfo.f173019d;
        by6Var.f395992h = reportInfo.f173020e;
        by6Var.f395993i = reportInfo.f173021f;
        by6Var.f395994m = reportInfo.f173022g;
        by6Var.f395995n = reportInfo.f173023h;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11453;
        lVar.f66576c = "/cgi-bin/micromsg-bin/webview_event_report_cgi";
        lVar.f66574a = by6Var;
        lVar.f66575b = new cy6();
        k(lVar.a());
    }
}
