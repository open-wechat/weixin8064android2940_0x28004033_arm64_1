package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.tasks.Task;

/* loaded from: classes14.dex */
public final class FirebaseAnalytics {
    private final zzgl zzacw;

    public FirebaseAnalytics(zzgl zzglVar) {
        Preconditions.checkNotNull(zzglVar);
        this.zzacw = zzglVar;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        return zzgl.zzg(context).zzjs();
    }

    public final Task<String> getAppInstanceId() {
        return this.zzacw.zzfu().getAppInstanceId();
    }

    public final void logEvent(String str, Bundle bundle) {
        this.zzacw.zzjr().logEvent(str, bundle);
    }

    public final void resetAnalyticsData() {
        this.zzacw.zzfu().resetAnalyticsData();
    }

    public final void setAnalyticsCollectionEnabled(boolean z16) {
        this.zzacw.zzjr().setMeasurementEnabled(z16);
    }

    public final void setCurrentScreen(Activity activity, String str, String str2) {
        this.zzacw.zzfy().setCurrentScreen(activity, str, str2);
    }

    public final void setMinimumSessionDuration(long j16) {
        this.zzacw.zzjr().setMinimumSessionDuration(j16);
    }

    public final void setSessionTimeoutDuration(long j16) {
        this.zzacw.zzjr().setSessionTimeoutDuration(j16);
    }

    public final void setUserId(String str) {
        this.zzacw.zzjr().setUserPropertyInternal("app", "_id", str);
    }

    public final void setUserProperty(String str, String str2) {
        this.zzacw.zzjr().setUserProperty(str, str2);
    }
}
