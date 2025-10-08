package com.tencent.mm.console;

import com.tencent.mm.autogen.events.SnsNewSyncObjectEvent;

/* loaded from: classes4.dex */
public class g implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        new SnsNewSyncObjectEvent().e();
    }
}
