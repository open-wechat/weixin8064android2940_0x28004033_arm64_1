package com.tencent.mm.plugin.webview.core;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes6.dex */
public final class j2 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f171827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f171828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f171829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f171830g;

    public j2(k2 k2Var, String str, long j16, int i16) {
        this.f171827d = k2Var;
        this.f171828e = str;
        this.f171829f = j16;
        this.f171830g = i16;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        this.f171827d.a(this.f171828e, this.f171829f, this.f171830g);
        return false;
    }
}
