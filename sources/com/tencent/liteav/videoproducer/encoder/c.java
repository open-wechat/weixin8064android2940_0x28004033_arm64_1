package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: classes13.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a */
    private final b f28695a;

    private c(b bVar) {
        this.f28695a = bVar;
    }

    public static Runnable a(b bVar) {
        return new c(bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f28695a;
        if (bVar.f28672e != null) {
            LiteavLog.w(bVar.f28668a, "onRequestRestart");
            bVar.f28672e.a();
        }
    }
}
