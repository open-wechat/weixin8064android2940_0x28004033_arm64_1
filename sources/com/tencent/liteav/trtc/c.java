package com.tencent.liteav.trtc;

/* loaded from: classes14.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TrtcCloudJni f28151a;

    private c(TrtcCloudJni trtcCloudJni) {
        this.f28151a = trtcCloudJni;
    }

    public static Runnable a(TrtcCloudJni trtcCloudJni) {
        return new c(trtcCloudJni);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28151a.hideFloatingWindow();
    }
}
