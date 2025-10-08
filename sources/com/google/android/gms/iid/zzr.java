package com.google.android.gms.iid;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes11.dex */
public final class zzr {
    private final ScheduledExecutorService zzbz;
    private zzt zzca;
    private int zzcb;
    private final Context zzk;

    public zzr(Context context) {
        this(context, Executors.newSingleThreadScheduledExecutor());
    }

    private final synchronized int zzq() {
        int i16;
        i16 = this.zzcb;
        this.zzcb = i16 + 1;
        return i16;
    }

    private zzr(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.zzca = new zzt(this);
        this.zzcb = 1;
        this.zzk = context.getApplicationContext();
        this.zzbz = scheduledExecutorService;
    }

    public final Task<Bundle> zzd(int i16, Bundle bundle) {
        return zzd(new zzab(zzq(), 1, bundle));
    }

    private final synchronized <T> Task<T> zzd(zzz<T> zzzVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(zzzVar).length() + 9);
        }
        if (!this.zzca.zze(zzzVar)) {
            zzt zztVar = new zzt(this);
            this.zzca = zztVar;
            zztVar.zze(zzzVar);
        }
        return zzzVar.zzcl.getTask();
    }
}
