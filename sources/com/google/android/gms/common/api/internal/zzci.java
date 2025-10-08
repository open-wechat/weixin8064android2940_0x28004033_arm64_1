package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;

/* loaded from: classes11.dex */
final class zzci implements Runnable {
    private final /* synthetic */ Result zzmk;
    private final /* synthetic */ zzch zzml;

    public zzci(zzch zzchVar, Result result) {
        this.zzml = zzchVar;
        this.zzmk = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                ThreadLocal<Boolean> threadLocal = BasePendingResult.zzez;
                threadLocal.set(Boolean.TRUE);
                this.zzml.zzmi.sendMessage(this.zzml.zzmi.obtainMessage(0, this.zzml.zzmd.onSuccess(this.zzmk)));
                threadLocal.set(Boolean.FALSE);
                zzch zzchVar = this.zzml;
                zzch.zzb(this.zzmk);
                GoogleApiClient googleApiClient = (GoogleApiClient) this.zzml.zzfc.get();
                if (googleApiClient != null) {
                    googleApiClient.zzb(this.zzml);
                }
            } catch (RuntimeException e16) {
                this.zzml.zzmi.sendMessage(this.zzml.zzmi.obtainMessage(1, e16));
                BasePendingResult.zzez.set(Boolean.FALSE);
                zzch zzchVar2 = this.zzml;
                zzch.zzb(this.zzmk);
                GoogleApiClient googleApiClient2 = (GoogleApiClient) this.zzml.zzfc.get();
                if (googleApiClient2 != null) {
                    googleApiClient2.zzb(this.zzml);
                }
            }
        } catch (Throwable th6) {
            BasePendingResult.zzez.set(Boolean.FALSE);
            zzch zzchVar3 = this.zzml;
            zzch.zzb(this.zzmk);
            GoogleApiClient googleApiClient3 = (GoogleApiClient) this.zzml.zzfc.get();
            if (googleApiClient3 != null) {
                googleApiClient3.zzb(this.zzml);
            }
            throw th6;
        }
    }
}
