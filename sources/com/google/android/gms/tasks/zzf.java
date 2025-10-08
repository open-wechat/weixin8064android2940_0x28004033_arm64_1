package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
final class zzf implements Runnable {
    private final /* synthetic */ Task zzafn;
    private final /* synthetic */ zze zzafp;

    public zzf(zze zzeVar, Task task) {
        this.zzafp = zzeVar;
        this.zzafn = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.zzafp.zzafl.then(this.zzafn);
            if (task == null) {
                this.zzafp.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.zzagd;
            task.addOnSuccessListener(executor, this.zzafp);
            task.addOnFailureListener(executor, this.zzafp);
            task.addOnCanceledListener(executor, this.zzafp);
        } catch (RuntimeExecutionException e16) {
            if (e16.getCause() instanceof Exception) {
                this.zzafp.zzafm.setException((Exception) e16.getCause());
            } else {
                this.zzafp.zzafm.setException(e16);
            }
        } catch (Exception e17) {
            this.zzafp.zzafm.setException(e17);
        }
    }
}
