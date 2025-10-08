package com.tencent.mm.plugin.subapp.jdbiz;

import com.tencent.mm.autogen.events.JDSysMsgNotifyEvent;

/* loaded from: classes9.dex */
public class p implements Runnable {
    public p(q qVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        new JDSysMsgNotifyEvent().e();
    }
}
