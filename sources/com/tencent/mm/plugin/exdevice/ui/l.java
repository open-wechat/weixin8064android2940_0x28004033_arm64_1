package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.autogen.events.StopAllChannelEvent;

/* loaded from: classes10.dex */
public class l implements Runnable {
    public l(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        new StopAllChannelEvent().e();
    }
}
