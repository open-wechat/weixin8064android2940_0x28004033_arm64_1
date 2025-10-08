package com.tencent.luggage.sdk.launching;

/* loaded from: classes8.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1 f29134d;

    public j(OnWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1 onWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1) {
        this.f29134d = onWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dead();
    }
}
