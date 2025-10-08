package com.google.android.gms.internal.measurement;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzjg;

/* loaded from: classes11.dex */
public final class zzjc<T extends Context & zzjg> {
    private final T zzabm;

    public zzjc(T t16) {
        Preconditions.checkNotNull(t16);
        this.zzabm = t16;
    }

    private final void zzb(Runnable runnable) {
        zzgl zzglVarZzg = zzgl.zzg(this.zzabm);
        zzglVarZzg.zzgd().zzc(new zzjf(this, zzglVarZzg, runnable));
    }

    private final zzfg zzge() {
        return zzgl.zzg(this.zzabm).zzge();
    }

    public final IBinder onBind(Intent intent) {
        if (intent == null) {
            zzge().zzim().log("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzgn(zzgl.zzg(this.zzabm));
        }
        zzge().zzip().zzg("onBind received unknown action", action);
        return null;
    }

    public final void onCreate() {
        zzgl.zzg(this.zzabm).zzge().zzit().log("Local AppMeasurementService is starting up");
    }

    public final void onDestroy() {
        zzgl.zzg(this.zzabm).zzge().zzit().log("Local AppMeasurementService is shutting down");
    }

    public final void onRebind(Intent intent) {
        if (intent == null) {
            zzge().zzim().log("onRebind called with null intent");
        } else {
            zzge().zzit().zzg("onRebind called. action", intent.getAction());
        }
    }

    public final int onStartCommand(final Intent intent, int i16, final int i17) {
        final zzfg zzfgVarZzge = zzgl.zzg(this.zzabm).zzge();
        if (intent == null) {
            zzfgVarZzge.zzip().log("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzfgVarZzge.zzit().zze("Local AppMeasurementService called. startId, action", Integer.valueOf(i17), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zzb(new Runnable(this, i17, zzfgVarZzge, intent) { // from class: com.google.android.gms.internal.measurement.zzjd
                private final int zzabp;
                private final zzjc zzapp;
                private final zzfg zzapq;
                private final Intent zzapr;

                {
                    this.zzapp = this;
                    this.zzabp = i17;
                    this.zzapq = zzfgVarZzge;
                    this.zzapr = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zzapp.zza(this.zzabp, this.zzapq, this.zzapr);
                }
            });
        }
        return 2;
    }

    public final boolean onStartJob(final JobParameters jobParameters) {
        final zzfg zzfgVarZzge = zzgl.zzg(this.zzabm).zzge();
        String string = jobParameters.getExtras().getString("action");
        zzfgVarZzge.zzit().zzg("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        zzb(new Runnable(this, zzfgVarZzge, jobParameters) { // from class: com.google.android.gms.internal.measurement.zzje
            private final JobParameters zzabs;
            private final zzjc zzapp;
            private final zzfg zzaps;

            {
                this.zzapp = this;
                this.zzaps = zzfgVarZzge;
                this.zzabs = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zzapp.zza(this.zzaps, this.zzabs);
            }
        });
        return true;
    }

    public final boolean onUnbind(Intent intent) {
        if (intent == null) {
            zzge().zzim().log("onUnbind called with null intent");
            return true;
        }
        zzge().zzit().zzg("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    public final /* synthetic */ void zza(int i16, zzfg zzfgVar, Intent intent) {
        if (this.zzabm.callServiceStopSelfResult(i16)) {
            zzfgVar.zzit().zzg("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i16));
            zzge().zzit().log("Completed wakeful intent.");
            this.zzabm.zzb(intent);
        }
    }

    public final /* synthetic */ void zza(zzfg zzfgVar, JobParameters jobParameters) {
        zzfgVar.zzit().log("AppMeasurementJobService processed last upload request.");
        this.zzabm.zza(jobParameters, false);
    }

    public static boolean zza(Context context, boolean z16) {
        Preconditions.checkNotNull(context);
        return zzka.zzc(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }
}
