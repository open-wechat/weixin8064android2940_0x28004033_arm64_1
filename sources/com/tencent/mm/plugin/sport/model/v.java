package com.tencent.mm.plugin.sport.model;

/* loaded from: classes11.dex */
public class v implements Runnable {
    public v(SportForegroundService sportForegroundService) {
    }

    @Override // java.lang.Runnable
    public void run() {
        SportForegroundService.a();
    }
}
