package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedHashMap;

@cv4.b
/* loaded from: classes7.dex */
public final class a3 extends bv4.w implements vr.x1 {
    public int aa(boolean z16) {
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(z16);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        return 101;
    }

    public void da(i8 msgInfo, String fileExt, int i16, String dataId) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        kotlin.jvm.internal.o.g(dataId, "dataId");
        com.tencent.mm.ui.report.k kVar = new com.tencent.mm.ui.report.k(msgInfo, fileExt, dataId);
        com.tencent.mm.ui.report.g.f196494e.getClass();
        com.tencent.mm.ui.report.g gVar = (com.tencent.mm.ui.report.g) ((LinkedHashMap) com.tencent.mm.ui.report.g.f196495f).get(Integer.valueOf(i16));
        if (gVar == null) {
            gVar = com.tencent.mm.ui.report.g.f196497h;
        }
        kVar.f196535k = gVar;
        com.tencent.mm.ui.report.y.f196550a.c(com.tencent.mm.ui.report.l.f196540g, kVar);
    }
}
