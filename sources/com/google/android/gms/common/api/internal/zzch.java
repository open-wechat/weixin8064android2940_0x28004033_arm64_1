package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class zzch<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
    private final WeakReference<GoogleApiClient> zzfc;
    private final zzcj zzmi;
    private ResultTransform<? super R, ? extends Result> zzmd = null;
    private zzch<? extends Result> zzme = null;
    private volatile ResultCallbacks<? super R> zzmf = null;
    private PendingResult<R> zzmg = null;
    private final Object zzfa = new Object();
    private Status zzmh = null;
    private boolean zzmj = false;

    public zzch(WeakReference<GoogleApiClient> weakReference) {
        Preconditions.checkNotNull(weakReference, "GoogleApiClient reference must not be null");
        this.zzfc = weakReference;
        GoogleApiClient googleApiClient = weakReference.get();
        this.zzmi = new zzcj(this, googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
    }

    public static void zzb(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException unused) {
                new StringBuilder(String.valueOf(result).length() + 18);
            }
        }
    }

    private final void zzcb() {
        if (this.zzmd == null && this.zzmf == null) {
            return;
        }
        GoogleApiClient googleApiClient = this.zzfc.get();
        if (!this.zzmj && this.zzmd != null && googleApiClient != null) {
            googleApiClient.zza(this);
            this.zzmj = true;
        }
        Status status = this.zzmh;
        if (status != null) {
            zze(status);
            return;
        }
        PendingResult<R> pendingResult = this.zzmg;
        if (pendingResult != null) {
            pendingResult.setResultCallback(this);
        }
    }

    private final boolean zzcd() {
        return (this.zzmf == null || this.zzfc.get() == null) ? false : true;
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    public final void andFinally(ResultCallbacks<? super R> resultCallbacks) {
        synchronized (this.zzfa) {
            boolean z16 = true;
            Preconditions.checkState(this.zzmf == null, "Cannot call andFinally() twice.");
            if (this.zzmd != null) {
                z16 = false;
            }
            Preconditions.checkState(z16, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zzmf = resultCallbacks;
            zzcb();
        }
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public final void onResult(R r16) {
        synchronized (this.zzfa) {
            if (!r16.getStatus().isSuccess()) {
                zzd(r16.getStatus());
                zzb(r16);
            } else if (this.zzmd != null) {
                zzbw.zzbe().submit(new zzci(this, r16));
            } else if (zzcd()) {
                this.zzmf.onSuccess(r16);
            }
        }
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    public final <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> resultTransform) {
        zzch<? extends Result> zzchVar;
        synchronized (this.zzfa) {
            boolean z16 = true;
            Preconditions.checkState(this.zzmd == null, "Cannot call then() twice.");
            if (this.zzmf != null) {
                z16 = false;
            }
            Preconditions.checkState(z16, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zzmd = resultTransform;
            zzchVar = new zzch<>(this.zzfc);
            this.zzme = zzchVar;
            zzcb();
        }
        return zzchVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zza(PendingResult<?> pendingResult) {
        synchronized (this.zzfa) {
            this.zzmg = pendingResult;
            zzcb();
        }
    }

    public final void zzcc() {
        this.zzmf = null;
    }

    public final void zzd(Status status) {
        synchronized (this.zzfa) {
            this.zzmh = status;
            zze(status);
        }
    }

    private final void zze(Status status) {
        synchronized (this.zzfa) {
            ResultTransform<? super R, ? extends Result> resultTransform = this.zzmd;
            if (resultTransform != null) {
                Status statusOnFailure = resultTransform.onFailure(status);
                Preconditions.checkNotNull(statusOnFailure, "onFailure must not return null");
                this.zzme.zzd(statusOnFailure);
            } else if (zzcd()) {
                this.zzmf.onFailure(status);
            }
        }
    }
}
