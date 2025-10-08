package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
final class zzv implements Runnable {
    private final /* synthetic */ Callable val$callable;
    private final /* synthetic */ zzu zzagj;

    public zzv(zzu zzuVar, Callable callable) {
        this.zzagj = zzuVar;
        this.val$callable = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzagj.setResult(this.val$callable.call());
        } catch (Exception e16) {
            this.zzagj.setException(e16);
        }
    }
}
