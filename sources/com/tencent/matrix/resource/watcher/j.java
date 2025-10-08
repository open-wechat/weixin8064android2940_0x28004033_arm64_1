package com.tencent.matrix.resource.watcher;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: a */
    public final Handler f34410a;

    /* renamed from: b */
    public final Handler f34411b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public long f34412c;

    public j(long j16, HandlerThread handlerThread) {
        this.f34410a = new Handler(handlerThread.getLooper());
        this.f34412c = j16;
    }

    public final void a(i iVar, int i16) {
        this.f34410a.postDelayed(new g(this, iVar, i16), this.f34412c);
    }
}
