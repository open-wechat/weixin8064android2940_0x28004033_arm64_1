package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.Map;

/* loaded from: classes6.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q f179118d = new q();

    @Override // java.lang.Runnable
    public final void run() {
        for (Map.Entry entry : z.f179188g.entrySet()) {
            z zVar = z.f179182a;
            String bizUserName = (String) entry.getKey();
            String finderFeedExportId = (String) entry.getValue();
            kotlin.jvm.internal.o.g(bizUserName, "bizUserName");
            kotlin.jvm.internal.o.g(finderFeedExportId, "finderFeedExportId");
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
            if (!zVar.l(bizUserName, finderFeedExportId)) {
                y3 y3Var = z.f179184c;
                int iO = y3Var.o("date-" + iCurrentTimeMillis + "-expose-live-bar-" + bizUserName, 0) + 1;
                ((r4) y3Var.i()).x("date-" + iCurrentTimeMillis + "-expose-live-bar-" + bizUserName, iO);
            }
            ((r4) z.f179184c.i()).A("live_bar_expose-exportId-" + ((String) entry.getKey()), (String) entry.getValue());
        }
        z.f179188g.clear();
    }
}
