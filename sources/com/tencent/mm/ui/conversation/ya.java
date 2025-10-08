package com.tencent.mm.ui.conversation;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes7.dex */
public class ya implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f195332d;

    public ya(gb gbVar) {
        this.f195332d = gbVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        gb gbVar = this.f195332d;
        gbVar.getClass();
        if (rg0.j1.a() && rz0.p0.b() == dr.h0.SUCC && !rz0.p0.g()) {
            nt0.n8.e().g(new rz0.s1(rz0.p0.f(), rz0.p0.d()));
        }
        Looper.myQueue().removeIdleHandler(gbVar.f194825m);
        return false;
    }
}
