package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;

/* loaded from: classes10.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SyncOfflineTokenEvent f143795d;

    /* renamed from: e */
    public final /* synthetic */ boolean f143796e;

    public c1(e1 e1Var, SyncOfflineTokenEvent syncOfflineTokenEvent, boolean z16) {
        this.f143795d = syncOfflineTokenEvent;
        this.f143796e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((rd5.t0) rd5.t0.f344539d).B(new b1(this));
    }
}
