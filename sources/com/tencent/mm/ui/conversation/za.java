package com.tencent.mm.ui.conversation;

import com.tencent.mm.autogen.events.APPHasInitEvent;

/* loaded from: classes9.dex */
public class za implements Runnable {
    public za(ab abVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RefreshHelper", "APPHasInitEvent begin", null);
        new APPHasInitEvent().e();
    }
}
