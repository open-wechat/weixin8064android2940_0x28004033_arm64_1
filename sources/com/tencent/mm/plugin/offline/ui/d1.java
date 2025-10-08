package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;

/* loaded from: classes10.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SyncOfflineTokenEvent f143801d;

    /* renamed from: e */
    public final /* synthetic */ boolean f143802e;

    public d1(e1 e1Var, SyncOfflineTokenEvent syncOfflineTokenEvent, boolean z16) {
        this.f143801d = syncOfflineTokenEvent;
        this.f143802e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f143801d.f52214g.getClass();
        com.tencent.mm.plugin.offline.c0.da().ya().e(this.f143802e);
    }
}
