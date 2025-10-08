package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.SimpleClientAdapter;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class zzag implements zzbc {
    private final zzbd zzhf;
    private boolean zzhg = false;

    public zzag(zzbd zzbdVar) {
        this.zzhf = zzbdVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void begin() {
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void connect() {
        if (this.zzhg) {
            this.zzhg = false;
            this.zzhf.zza(new zzai(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final boolean disconnect() {
        if (this.zzhg) {
            return false;
        }
        if (!this.zzhf.zzfq.zzba()) {
            this.zzhf.zzf(null);
            return true;
        }
        this.zzhg = true;
        Iterator<zzch> it = this.zzhf.zzfq.zziq.iterator();
        while (it.hasNext()) {
            it.next().zzcc();
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T t16) {
        return (T) execute(t16);
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T t16) {
        try {
            this.zzhf.zzfq.zzir.zzb(t16);
            zzav zzavVar = this.zzhf.zzfq;
            Api.Client client = zzavVar.zzil.get(t16.getClientKey());
            Preconditions.checkNotNull(client, "Appropriate Api was not requested.");
            if (client.isConnected() || !this.zzhf.zzjb.containsKey(t16.getClientKey())) {
                boolean z16 = client instanceof SimpleClientAdapter;
                A client2 = client;
                if (z16) {
                    client2 = ((SimpleClientAdapter) client).getClient();
                }
                t16.run(client2);
            } else {
                t16.setFailedResult(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.zzhf.zza(new zzah(this, this));
        }
        return t16;
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void onConnectionSuspended(int i16) {
        this.zzhf.zzf(null);
        this.zzhf.zzjf.zzb(i16, this.zzhg);
    }

    public final void zzap() {
        if (this.zzhg) {
            this.zzhg = false;
            this.zzhf.zzfq.zzir.release();
            disconnect();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbc
    public final void zza(ConnectionResult connectionResult, Api<?> api, boolean z16) {
    }
}
