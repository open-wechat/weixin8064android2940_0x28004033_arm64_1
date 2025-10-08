package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes11.dex */
abstract class zzc<T> extends zzb {
    protected final TaskCompletionSource<T> zzdu;

    public zzc(int i16, TaskCompletionSource<T> taskCompletionSource) {
        super(i16);
        this.zzdu = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.zzb
    public void zza(Status status) {
        this.zzdu.trySetException(new ApiException(status));
    }

    public abstract void zzb(GoogleApiManager.zza<?> zzaVar);

    @Override // com.google.android.gms.common.api.internal.zzb
    public final void zza(GoogleApiManager.zza<?> zzaVar) throws DeadObjectException {
        try {
            zzb(zzaVar);
        } catch (DeadObjectException e16) {
            zza(zzb.zza(e16));
            throw e16;
        } catch (RemoteException e17) {
            zza(zzb.zza(e17));
        } catch (RuntimeException e18) {
            zza(e18);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzb
    public void zza(zzaa zzaaVar, boolean z16) {
    }

    @Override // com.google.android.gms.common.api.internal.zzb
    public void zza(RuntimeException runtimeException) {
        this.zzdu.trySetException(runtimeException);
    }
}
