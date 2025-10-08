package com.tencent.liteav.audio2;

/* loaded from: classes11.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final AndroidInterruptedStateListener f27783a;

    private b(AndroidInterruptedStateListener androidInterruptedStateListener) {
        this.f27783a = androidInterruptedStateListener;
    }

    public static Runnable a(AndroidInterruptedStateListener androidInterruptedStateListener) {
        return new b(androidInterruptedStateListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidInterruptedStateListener.lambda$unregisterAudioRecordingCallback$1(this.f27783a);
    }
}
