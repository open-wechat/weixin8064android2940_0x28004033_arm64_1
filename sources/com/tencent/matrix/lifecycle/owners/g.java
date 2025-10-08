package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f34156d;

    public g(h hVar) {
        this.f34156d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f34156d.f34160d;
        try {
            ForegroundServiceLifecycleOwner.INSTANCE.hasForegroundService();
        } catch (Throwable th6) {
            vi.j.d("Matrix.lifecycle.FgService", th6, "", new Object[0]);
        }
    }
}
