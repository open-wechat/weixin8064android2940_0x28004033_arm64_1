package com.tencent.mm.booter;

import android.os.Looper;
import com.tencent.mm.autogen.events.PushKeepAliveEvent;

/* loaded from: classes11.dex */
public class f0 implements Runnable {
    public f0(MMReceivers$AlarmReceiver mMReceivers$AlarmReceiver) {
    }

    @Override // java.lang.Runnable
    public void run() {
        new PushKeepAliveEvent().b(Looper.getMainLooper());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlarmReceiver", "onReceive() publish PushKeepAliveEvent", null);
    }
}
