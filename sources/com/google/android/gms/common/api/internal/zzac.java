package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes11.dex */
final class zzac implements OnCompleteListener {
    private final /* synthetic */ zzaa zzgz;
    private final /* synthetic */ TaskCompletionSource zzha;

    public zzac(zzaa zzaaVar, TaskCompletionSource taskCompletionSource) {
        this.zzgz = zzaaVar;
        this.zzha = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        this.zzgz.zzgx.remove(this.zzha);
    }
}
