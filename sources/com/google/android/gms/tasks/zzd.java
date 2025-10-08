package com.google.android.gms.tasks;

/* loaded from: classes11.dex */
final class zzd implements Runnable {
    private final /* synthetic */ Task zzafn;
    private final /* synthetic */ zzc zzafo;

    public zzd(zzc zzcVar, Task task) {
        this.zzafo = zzcVar;
        this.zzafn = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzafn.isCanceled()) {
            this.zzafo.zzafm.zzdp();
            return;
        }
        try {
            this.zzafo.zzafm.setResult(this.zzafo.zzafl.then(this.zzafn));
        } catch (RuntimeExecutionException e16) {
            if (e16.getCause() instanceof Exception) {
                this.zzafo.zzafm.setException((Exception) e16.getCause());
            } else {
                this.zzafo.zzafm.setException(e16);
            }
        } catch (Exception e17) {
            this.zzafo.zzafm.setException(e17);
        }
    }
}
