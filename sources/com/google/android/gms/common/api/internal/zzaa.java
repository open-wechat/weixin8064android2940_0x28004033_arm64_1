package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class zzaa {
    private final Map<BasePendingResult<?>, Boolean> zzgw = Collections.synchronizedMap(new WeakHashMap());
    private final Map<TaskCompletionSource<?>, Boolean> zzgx = Collections.synchronizedMap(new WeakHashMap());

    public final boolean zzaj() {
        return (this.zzgw.isEmpty() && this.zzgx.isEmpty()) ? false : true;
    }

    public final void zzak() {
        zza(false, GoogleApiManager.zzjj);
    }

    public final void zzal() {
        zza(true, zzck.zzmm);
    }

    public final void zza(BasePendingResult<? extends Result> basePendingResult, boolean z16) {
        this.zzgw.put(basePendingResult, Boolean.valueOf(z16));
        basePendingResult.addStatusListener(new zzab(this, basePendingResult));
    }

    public final <TResult> void zza(TaskCompletionSource<TResult> taskCompletionSource, boolean z16) {
        this.zzgx.put(taskCompletionSource, Boolean.valueOf(z16));
        taskCompletionSource.getTask().addOnCompleteListener(new zzac(this, taskCompletionSource));
    }

    private final void zza(boolean z16, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.zzgw) {
            map = new HashMap(this.zzgw);
        }
        synchronized (this.zzgx) {
            map2 = new HashMap(this.zzgx);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z16 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).zzb(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z16 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ApiException(status));
            }
        }
    }
}
