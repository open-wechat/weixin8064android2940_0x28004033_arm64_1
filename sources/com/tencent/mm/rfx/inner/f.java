package com.tencent.mm.rfx.inner;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f181762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HandlerThread f181763e;

    public f(RfxHardwareDecoder rfxHardwareDecoder, Runnable runnable, HandlerThread handlerThread) {
        this.f181762d = runnable;
        this.f181763e = handlerThread;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181762d.run();
        RfxHardwareDecoder.decoderThreadCount.getAndDecrement();
        new Handler(Looper.getMainLooper()).post(new e(this));
    }
}
