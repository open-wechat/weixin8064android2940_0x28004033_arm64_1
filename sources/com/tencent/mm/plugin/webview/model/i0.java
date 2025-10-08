package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public class i0 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f172904d;

    public i0(Runnable runnable) {
        this.f172904d = runnable;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Runnable runnable = this.f172904d;
        if (runnable == null) {
            return false;
        }
        runnable.run();
        return false;
    }
}
