package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class zzau implements zzbc {
    private final zzbd zzhf;

    public zzau(zzbd zzbdVar) {
        this.zzhf = zzbdVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void begin() {
        Iterator<Api.Client> it = this.zzhf.zzil.values().iterator();
        while (it.hasNext()) {
            it.next().disconnect();
        }
        this.zzhf.zzfq.zzim = Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void connect() {
        this.zzhf.zzbc();
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final boolean disconnect() {
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T t16) {
        this.zzhf.zzfq.zzgo.add(t16);
        return t16;
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T t16) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void onConnectionSuspended(int i16) {
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void zza(ConnectionResult connectionResult, Api<?> api, boolean z16) {
    }
}
