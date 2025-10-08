package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;

/* loaded from: classes11.dex */
final class zzgd implements Runnable {
    private final /* synthetic */ Context val$context;
    private final /* synthetic */ zzgl zzalb;
    private final /* synthetic */ zzfg zzalc;
    private final /* synthetic */ long zzald;
    private final /* synthetic */ Bundle zzale;
    private final /* synthetic */ BroadcastReceiver.PendingResult zzqu;

    public zzgd(zzgb zzgbVar, zzgl zzglVar, long j16, Bundle bundle, Context context, zzfg zzfgVar, BroadcastReceiver.PendingResult pendingResult) {
        this.zzalb = zzglVar;
        this.zzald = j16;
        this.zzale = bundle;
        this.val$context = context;
        this.zzalc = zzfgVar;
        this.zzqu = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16 = this.zzalb.zzgf().zzajz.get();
        long j17 = this.zzald;
        if (j16 > 0 && (j17 >= j16 || j17 <= 0)) {
            j17 = j16 - 1;
        }
        if (j17 > 0) {
            this.zzale.putLong("click_timestamp", j17);
        }
        this.zzale.putString("_cis", "referrer broadcast");
        AppMeasurement.getInstance(this.val$context).logEventInternal("auto", "_cmp", this.zzale);
        this.zzalc.zzit().log("Install campaign recorded");
        BroadcastReceiver.PendingResult pendingResult = this.zzqu;
        if (pendingResult != null) {
            pendingResult.finish();
        }
    }
}
