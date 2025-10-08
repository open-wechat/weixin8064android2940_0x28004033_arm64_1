package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
final class zzl {
    private final int zzet;
    private final ConnectionResult zzeu;

    public zzl(ConnectionResult connectionResult, int i16) {
        Preconditions.checkNotNull(connectionResult);
        this.zzeu = connectionResult;
        this.zzet = i16;
    }

    public final ConnectionResult getConnectionResult() {
        return this.zzeu;
    }

    public final int zzu() {
        return this.zzet;
    }
}
