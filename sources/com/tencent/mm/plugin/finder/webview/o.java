package com.tencent.mm.plugin.finder.webview;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes6.dex */
public final class o implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f128713d;

    public o(di5.a aVar) {
        this.f128713d = aVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        this.f128713d.invoke();
        return false;
    }
}
