package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.OptionalPendingResultImpl;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class PendingResults {

    public static final class zza<R extends Result> extends BasePendingResult<R> {
        private final R zzdl;

        public zza(R r16) {
            super(Looper.getMainLooper());
            this.zzdl = r16;
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final R createFailedResult(Status status) {
            if (status.getStatusCode() == this.zzdl.getStatus().getStatusCode()) {
                return this.zzdl;
            }
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    public static final class zzb<R extends Result> extends BasePendingResult<R> {
        private final R zzdm;

        public zzb(GoogleApiClient googleApiClient, R r16) {
            super(googleApiClient);
            this.zzdm = r16;
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final R createFailedResult(Status status) {
            return this.zzdm;
        }
    }

    public static final class zzc<R extends Result> extends BasePendingResult<R> {
        public zzc(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final R createFailedResult(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    private PendingResults() {
    }

    public static PendingResult<Status> canceledPendingResult() {
        StatusPendingResult statusPendingResult = new StatusPendingResult(Looper.getMainLooper());
        statusPendingResult.cancel();
        return statusPendingResult;
    }

    public static <R extends Result> PendingResult<R> immediateFailedResult(R r16, GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(r16, "Result must not be null");
        Preconditions.checkArgument(!r16.getStatus().isSuccess(), "Status code must not be SUCCESS");
        zzb zzbVar = new zzb(googleApiClient, r16);
        zzbVar.setResult(r16);
        return zzbVar;
    }

    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(R r16) {
        Preconditions.checkNotNull(r16, "Result must not be null");
        zzc zzcVar = new zzc(null);
        zzcVar.setResult(r16);
        return new OptionalPendingResultImpl(zzcVar);
    }

    public static <R extends Result> PendingResult<R> canceledPendingResult(R r16) {
        Preconditions.checkNotNull(r16, "Result must not be null");
        Preconditions.checkArgument(r16.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
        zza zzaVar = new zza(r16);
        zzaVar.cancel();
        return zzaVar;
    }

    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(R r16, GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(r16, "Result must not be null");
        zzc zzcVar = new zzc(googleApiClient);
        zzcVar.setResult(r16);
        return new OptionalPendingResultImpl(zzcVar);
    }

    public static PendingResult<Status> immediatePendingResult(Status status) {
        Preconditions.checkNotNull(status, "Result must not be null");
        StatusPendingResult statusPendingResult = new StatusPendingResult(Looper.getMainLooper());
        statusPendingResult.setResult(status);
        return statusPendingResult;
    }

    public static PendingResult<Status> immediatePendingResult(Status status, GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(status, "Result must not be null");
        StatusPendingResult statusPendingResult = new StatusPendingResult(googleApiClient);
        statusPendingResult.setResult(status);
        return statusPendingResult;
    }
}
