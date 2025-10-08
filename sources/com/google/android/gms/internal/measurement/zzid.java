package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes14.dex */
final class zzid implements Application.ActivityLifecycleCallbacks {
    private final /* synthetic */ zzhk zzanw;

    private zzid(zzhk zzhkVar) {
        this.zzanw = zzhkVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Uri data;
        try {
            this.zzanw.zzge().zzit().log("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent != null && (data = intent.getData()) != null && data.isHierarchical()) {
                if (bundle == null) {
                    Bundle bundleZza = this.zzanw.zzgb().zza(data);
                    this.zzanw.zzgb();
                    String str = zzka.zzd(intent) ? "gs" : "auto";
                    if (bundleZza != null) {
                        this.zzanw.logEvent(str, "_cmp", bundleZza);
                    }
                }
                String queryParameter = data.getQueryParameter("referrer");
                if (TextUtils.isEmpty(queryParameter)) {
                    return;
                }
                if (!(queryParameter.contains("gclid") && (queryParameter.contains("utm_campaign") || queryParameter.contains("utm_source") || queryParameter.contains("utm_medium") || queryParameter.contains("utm_term") || queryParameter.contains("utm_content")))) {
                    this.zzanw.zzge().zzis().log("Activity created with data 'referrer' param without gclid and at least one utm field");
                    return;
                } else {
                    this.zzanw.zzge().zzis().zzg("Activity created with referrer", queryParameter);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        this.zzanw.setUserProperty("auto", "_ldl", queryParameter);
                    }
                }
            }
        } catch (Exception e16) {
            this.zzanw.zzge().zzim().zzg("Throwable caught in onActivityCreated", e16);
        }
        this.zzanw.zzfy().onActivityCreated(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.zzanw.zzfy().onActivityDestroyed(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.zzanw.zzfy().onActivityPaused(activity);
        zzjh zzjhVarZzgc = this.zzanw.zzgc();
        zzjhVarZzgc.zzgd().zzc(new zzjl(zzjhVarZzgc, zzjhVarZzgc.zzbt().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.zzanw.zzfy().onActivityResumed(activity);
        zzjh zzjhVarZzgc = this.zzanw.zzgc();
        zzjhVarZzgc.zzgd().zzc(new zzjk(zzjhVarZzgc, zzjhVarZzgc.zzbt().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.zzanw.zzfy().onActivitySaveInstanceState(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public /* synthetic */ zzid(zzhk zzhkVar, zzhl zzhlVar) {
        this(zzhkVar);
    }
}
