package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class ab implements Runnable {
    public ab(gb gbVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!com.tencent.mm.sdk.platformtools.a3.f181962c) {
            com.tencent.mm.sdk.platformtools.a3.f181962c = true;
            com.tencent.mm.sdk.platformtools.x3.i(new za(this), 100L);
        }
        com.tencent.mm.plugin.report.service.f0.b(8);
    }
}
