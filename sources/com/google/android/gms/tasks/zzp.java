package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
final class zzp implements Runnable {
    private final /* synthetic */ Task zzafn;
    private final /* synthetic */ zzo zzafz;

    public zzp(zzo zzoVar, Task task) {
        this.zzafz = zzoVar;
        this.zzafn = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskThen = this.zzafz.zzafy.then(this.zzafn.getResult());
            if (taskThen == null) {
                this.zzafz.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.zzagd;
            taskThen.addOnSuccessListener(executor, this.zzafz);
            taskThen.addOnFailureListener(executor, this.zzafz);
            taskThen.addOnCanceledListener(executor, this.zzafz);
        } catch (RuntimeExecutionException e16) {
            if (e16.getCause() instanceof Exception) {
                this.zzafz.onFailure((Exception) e16.getCause());
            } else {
                this.zzafz.onFailure(e16);
            }
        } catch (CancellationException unused) {
            this.zzafz.onCanceled();
        } catch (Exception e17) {
            this.zzafz.onFailure(e17);
        }
    }
}
