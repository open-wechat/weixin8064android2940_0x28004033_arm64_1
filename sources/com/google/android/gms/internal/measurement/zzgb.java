package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class zzgb {
    private final zzge zzala;

    public zzgb(zzge zzgeVar) {
        Preconditions.checkNotNull(zzgeVar);
        this.zzala = zzgeVar;
    }

    public static boolean zza(Context context) {
        ActivityInfo receiverInfo;
        Preconditions.checkNotNull(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public final void onReceive(Context context, Intent intent) {
        zzgl zzglVarZzg = zzgl.zzg(context);
        zzfg zzfgVarZzge = zzglVarZzg.zzge();
        if (intent == null) {
            zzfgVarZzge.zzip().log("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        zzfgVarZzge.zzit().zzg("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            zzfgVarZzge.zzit().log("Starting wakeful intent.");
            this.zzala.doStartService(context, className);
            return;
        }
        if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            try {
                zzglVarZzg.zzgd().zzc(new zzgc(this, zzglVarZzg, zzfgVarZzge));
            } catch (Exception e16) {
                zzfgVarZzge.zzip().zzg("Install Referrer Reporter encountered a problem", e16);
            }
            BroadcastReceiver.PendingResult pendingResultDoGoAsync = this.zzala.doGoAsync();
            String stringExtra = intent.getStringExtra("referrer");
            if (stringExtra == null) {
                zzfgVarZzge.zzit().log("Install referrer extras are null");
                if (pendingResultDoGoAsync != null) {
                    pendingResultDoGoAsync.finish();
                    return;
                }
                return;
            }
            zzfgVarZzge.zzir().zzg("Install referrer extras are", stringExtra);
            if (!stringExtra.contains("?")) {
                stringExtra = stringExtra.length() != 0 ? "?".concat(stringExtra) : new String("?");
            }
            Bundle bundleZza = zzglVarZzg.zzgb().zza(Uri.parse(stringExtra));
            if (bundleZza == null) {
                zzfgVarZzge.zzit().log("No campaign defined in install referrer broadcast");
                if (pendingResultDoGoAsync != null) {
                    pendingResultDoGoAsync.finish();
                    return;
                }
                return;
            }
            long longExtra = 1000 * intent.getLongExtra("referrer_timestamp_seconds", 0L);
            if (longExtra == 0) {
                zzfgVarZzge.zzip().log("Install referrer is missing timestamp");
            }
            zzglVarZzg.zzgd().zzc(new zzgd(this, zzglVarZzg, longExtra, bundleZza, context, zzfgVarZzge, pendingResultDoGoAsync));
        }
    }
}
