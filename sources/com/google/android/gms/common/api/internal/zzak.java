package com.google.android.gms.common.api.internal;

/* loaded from: classes11.dex */
final class zzak implements Runnable {
    private final /* synthetic */ zzaj zzhv;

    public zzak(zzaj zzajVar) {
        this.zzhv = zzajVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzhv.zzgk.cancelAvailabilityErrorNotifications(this.zzhv.mContext);
    }
}
