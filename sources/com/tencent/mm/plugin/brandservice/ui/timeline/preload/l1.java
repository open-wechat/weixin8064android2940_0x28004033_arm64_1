package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes6.dex */
public final class l1 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f88996d;

    public l1(int i16) {
        this.f88996d = i16;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        p1.f89025a.o(this.f88996d);
        p1.f89026b.set(false);
        return false;
    }
}
