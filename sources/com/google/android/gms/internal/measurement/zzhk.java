package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import t0.b;

/* loaded from: classes14.dex */
public final class zzhk extends zzhh {
    protected zzid zzanp;
    private AppMeasurement.EventInterceptor zzanq;
    private final Set<AppMeasurement.OnEventListener> zzanr;
    private boolean zzans;
    private final AtomicReference<String> zzant;
    protected boolean zzanu;

    public zzhk(zzgl zzglVar) {
        super(zzglVar);
        this.zzanr = new CopyOnWriteArraySet();
        this.zzanu = true;
        this.zzant = new AtomicReference<>();
    }

    private final Map<String, Object> zzb(String str, String str2, String str3, boolean z16) {
        zzfi zzfiVarZzip;
        String str4;
        if (zzgd().zzjk()) {
            zzfiVarZzip = zzge().zzim();
            str4 = "Cannot get user properties from analytics worker thread";
        } else {
            zzgd();
            if (zzgg.isMainThread()) {
                zzfiVarZzip = zzge().zzim();
                str4 = "Cannot get user properties from main thread";
            } else {
                AtomicReference atomicReference = new AtomicReference();
                synchronized (atomicReference) {
                    this.zzacw.zzgd().zzc(new zzhu(this, atomicReference, str, str2, str3, z16));
                    try {
                        atomicReference.wait(5000L);
                    } catch (InterruptedException e16) {
                        zzge().zzip().zzg("Interrupted waiting for get user properties", e16);
                    }
                }
                List<zzjx> list = (List) atomicReference.get();
                if (list != null) {
                    b bVar = new b(list.size());
                    for (zzjx zzjxVar : list) {
                        bVar.put(zzjxVar.name, zzjxVar.getValue());
                    }
                    return bVar;
                }
                zzfiVarZzip = zzge().zzip();
                str4 = "Timed out waiting for get user properties";
            }
        }
        zzfiVarZzip.log(str4);
        return Collections.emptyMap();
    }

    public final void zzc(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        zzab();
        zzch();
        Preconditions.checkNotNull(conditionalUserProperty);
        Preconditions.checkNotEmpty(conditionalUserProperty.mName);
        if (!this.zzacw.isEnabled()) {
            zzge().zzis().log("Conditional property not cleared since Firebase Analytics is disabled");
            return;
        }
        try {
            zzfx().zzd(new zzed(conditionalUserProperty.mAppId, conditionalUserProperty.mOrigin, new zzjx(conditionalUserProperty.mName, 0L, null, null), conditionalUserProperty.mCreationTimestamp, conditionalUserProperty.mActive, conditionalUserProperty.mTriggerEventName, null, conditionalUserProperty.mTriggerTimeout, null, conditionalUserProperty.mTimeToLive, zzgb().zza(conditionalUserProperty.mExpiredEventName, conditionalUserProperty.mExpiredEventParams, conditionalUserProperty.mOrigin, conditionalUserProperty.mCreationTimestamp, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    private final List<AppMeasurement.ConditionalUserProperty> zzf(String str, String str2, String str3) {
        zzfi zzfiVarZzim;
        String str4;
        if (zzgd().zzjk()) {
            zzfiVarZzim = zzge().zzim();
            str4 = "Cannot get conditional user properties from analytics worker thread";
        } else {
            zzgd();
            if (!zzgg.isMainThread()) {
                AtomicReference atomicReference = new AtomicReference();
                synchronized (atomicReference) {
                    this.zzacw.zzgd().zzc(new zzht(this, atomicReference, str, str2, str3));
                    try {
                        atomicReference.wait(5000L);
                    } catch (InterruptedException e16) {
                        zzge().zzip().zze("Interrupted waiting for get conditional user properties", str, e16);
                    }
                }
                List<zzed> list = (List) atomicReference.get();
                if (list == null) {
                    zzge().zzip().zzg("Timed out waiting for get conditional user properties", str);
                    return Collections.emptyList();
                }
                ArrayList arrayList = new ArrayList(list.size());
                for (zzed zzedVar : list) {
                    AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
                    conditionalUserProperty.mAppId = str;
                    conditionalUserProperty.mOrigin = str2;
                    conditionalUserProperty.mCreationTimestamp = zzedVar.creationTimestamp;
                    zzjx zzjxVar = zzedVar.zzaep;
                    conditionalUserProperty.mName = zzjxVar.name;
                    conditionalUserProperty.mValue = zzjxVar.getValue();
                    conditionalUserProperty.mActive = zzedVar.active;
                    conditionalUserProperty.mTriggerEventName = zzedVar.triggerEventName;
                    zzeu zzeuVar = zzedVar.zzaeq;
                    if (zzeuVar != null) {
                        conditionalUserProperty.mTimedOutEventName = zzeuVar.name;
                        zzer zzerVar = zzeuVar.zzafq;
                        if (zzerVar != null) {
                            conditionalUserProperty.mTimedOutEventParams = zzerVar.zzif();
                        }
                    }
                    conditionalUserProperty.mTriggerTimeout = zzedVar.triggerTimeout;
                    zzeu zzeuVar2 = zzedVar.zzaer;
                    if (zzeuVar2 != null) {
                        conditionalUserProperty.mTriggeredEventName = zzeuVar2.name;
                        zzer zzerVar2 = zzeuVar2.zzafq;
                        if (zzerVar2 != null) {
                            conditionalUserProperty.mTriggeredEventParams = zzerVar2.zzif();
                        }
                    }
                    conditionalUserProperty.mTriggeredTimestamp = zzedVar.zzaep.zzaqz;
                    conditionalUserProperty.mTimeToLive = zzedVar.timeToLive;
                    zzeu zzeuVar3 = zzedVar.zzaes;
                    if (zzeuVar3 != null) {
                        conditionalUserProperty.mExpiredEventName = zzeuVar3.name;
                        zzer zzerVar3 = zzeuVar3.zzafq;
                        if (zzerVar3 != null) {
                            conditionalUserProperty.mExpiredEventParams = zzerVar3.zzif();
                        }
                    }
                    arrayList.add(conditionalUserProperty);
                }
                return arrayList;
            }
            zzfiVarZzim = zzge().zzim();
            str4 = "Cannot get conditional user properties from main thread";
        }
        zzfiVarZzim.log(str4);
        return Collections.emptyList();
    }

    public final void zzi(boolean z16) {
        zzab();
        zzch();
        zzge().zzis().zzg("Setting app measurement enabled (FE)", Boolean.valueOf(z16));
        zzgf().setMeasurementEnabled(z16);
        if (!zzgg().zzaz(zzfv().zzah())) {
            zzfx().zzke();
        } else if (!this.zzacw.isEnabled() || !this.zzanu) {
            zzfx().zzke();
        } else {
            zzge().zzis().log("Recording app launch after enabling measurement for the first time (FE)");
            zzkb();
        }
    }

    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        zza((String) null, str, str2, bundle);
    }

    public final void clearConditionalUserPropertyAs(String str, String str2, String str3, Bundle bundle) {
        Preconditions.checkNotEmpty(str);
        zzfr();
        zza(str, str2, str3, bundle);
    }

    public final Task<String> getAppInstanceId() {
        try {
            String strZzja = zzgf().zzja();
            return strZzja != null ? Tasks.forResult(strZzja) : Tasks.call(zzgd().zzjl(), new zzho(this));
        } catch (Exception e16) {
            zzge().zzip().log("Failed to schedule task for getAppInstanceId");
            return Tasks.forException(e16);
        }
    }

    public final List<AppMeasurement.ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        return zzf(null, str, str2);
    }

    public final List<AppMeasurement.ConditionalUserProperty> getConditionalUserPropertiesAs(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzfr();
        return zzf(str, str2, str3);
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public final Map<String, Object> getUserProperties(String str, String str2, boolean z16) {
        return zzb(null, str, str2, z16);
    }

    public final Map<String, Object> getUserPropertiesAs(String str, String str2, String str3, boolean z16) {
        Preconditions.checkNotEmpty(str);
        zzfr();
        return zzb(str, str2, str3, z16);
    }

    public final void logEvent(String str, String str2, Bundle bundle) {
        zza(str, str2, bundle, true, this.zzanq == null || zzka.zzci(str2), false, null);
    }

    public final void registerOnMeasurementEventListener(AppMeasurement.OnEventListener onEventListener) {
        zzch();
        Preconditions.checkNotNull(onEventListener);
        if (this.zzanr.add(onEventListener)) {
            return;
        }
        zzge().zzip().log("OnEventListener already registered");
    }

    public final void resetAnalyticsData() {
        zzgd().zzc(new zzhq(this, zzbt().currentTimeMillis()));
    }

    public final void setConditionalUserProperty(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        Preconditions.checkNotNull(conditionalUserProperty);
        AppMeasurement.ConditionalUserProperty conditionalUserProperty2 = new AppMeasurement.ConditionalUserProperty(conditionalUserProperty);
        if (!TextUtils.isEmpty(conditionalUserProperty2.mAppId)) {
            zzge().zzip().log("Package name should be null when calling setConditionalUserProperty");
        }
        conditionalUserProperty2.mAppId = null;
        zza(conditionalUserProperty2);
    }

    public final void setConditionalUserPropertyAs(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        Preconditions.checkNotNull(conditionalUserProperty);
        Preconditions.checkNotEmpty(conditionalUserProperty.mAppId);
        zzfr();
        zza(new AppMeasurement.ConditionalUserProperty(conditionalUserProperty));
    }

    public final void setEventInterceptor(AppMeasurement.EventInterceptor eventInterceptor) {
        AppMeasurement.EventInterceptor eventInterceptor2;
        zzab();
        zzch();
        if (eventInterceptor != null && eventInterceptor != (eventInterceptor2 = this.zzanq)) {
            Preconditions.checkState(eventInterceptor2 == null, "EventInterceptor already set.");
        }
        this.zzanq = eventInterceptor;
    }

    public final void setMeasurementEnabled(boolean z16) {
        zzch();
        zzgd().zzc(new zzhz(this, z16));
    }

    public final void setMinimumSessionDuration(long j16) {
        zzgd().zzc(new zzia(this, j16));
    }

    public final void setSessionTimeoutDuration(long j16) {
        zzgd().zzc(new zzib(this, j16));
    }

    public final void setUserProperty(String str, String str2, Object obj) {
        Preconditions.checkNotEmpty(str);
        long jCurrentTimeMillis = zzbt().currentTimeMillis();
        int iZzcf = zzgb().zzcf(str2);
        if (iZzcf != 0) {
            zzgb();
            this.zzacw.zzgb().zza(iZzcf, "_ev", zzka.zza(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (obj == null) {
            zza(str, str2, jCurrentTimeMillis, (Object) null);
            return;
        }
        int iZzi = zzgb().zzi(str2, obj);
        if (iZzi != 0) {
            zzgb();
            this.zzacw.zzgb().zza(iZzi, "_ev", zzka.zza(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
        } else {
            Object objZzj = zzgb().zzj(str2, obj);
            if (objZzj != null) {
                zza(str, str2, jCurrentTimeMillis, objZzj);
            }
        }
    }

    public final void unregisterOnMeasurementEventListener(AppMeasurement.OnEventListener onEventListener) {
        zzch();
        Preconditions.checkNotNull(onEventListener);
        if (this.zzanr.remove(onEventListener)) {
            return;
        }
        zzge().zzip().log("OnEventListener had not been registered");
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    public final String zzae(long j16) {
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            zzgd().zzc(new zzhp(this, atomicReference));
            try {
                atomicReference.wait(j16);
            } catch (InterruptedException unused) {
                zzge().zzip().log("Interrupted waiting for app instance id");
                return null;
            }
        }
        return (String) atomicReference.get();
    }

    public final void zzbr(String str) {
        this.zzant.set(str);
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfr() {
        super.zzfr();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfs() {
        super.zzfs();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzdu zzft() {
        return super.zzft();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzhk zzfu() {
        return super.zzfu();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfb zzfv() {
        return super.zzfv();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzeo zzfw() {
        return super.zzfw();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzii zzfx() {
        return super.zzfx();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzif zzfy() {
        return super.zzfy();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfc zzfz() {
        return super.zzfz();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfe zzga() {
        return super.zzga();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzka zzgb() {
        return super.zzgb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzjh zzgc() {
        return super.zzgc();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzgg zzgd() {
        return super.zzgd();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzfg zzge() {
        return super.zzge();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfr zzgf() {
        return super.zzgf();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzef zzgg() {
        return super.zzgg();
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final boolean zzhf() {
        return false;
    }

    public final String zzhm() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzgd().zza(atomicReference, 15000L, "String test flag value", new zzhv(this, atomicReference));
    }

    public final List<zzjx> zzj(boolean z16) {
        zzfi zzfiVarZzip;
        String str;
        zzch();
        zzge().zzis().log("Fetching user attributes (FE)");
        if (zzgd().zzjk()) {
            zzfiVarZzip = zzge().zzim();
            str = "Cannot get all user properties from analytics worker thread";
        } else {
            zzgd();
            if (zzgg.isMainThread()) {
                zzfiVarZzip = zzge().zzim();
                str = "Cannot get all user properties from main thread";
            } else {
                AtomicReference atomicReference = new AtomicReference();
                synchronized (atomicReference) {
                    this.zzacw.zzgd().zzc(new zzhn(this, atomicReference, z16));
                    try {
                        atomicReference.wait(5000L);
                    } catch (InterruptedException e16) {
                        zzge().zzip().zzg("Interrupted waiting for get user properties", e16);
                    }
                }
                List<zzjx> list = (List) atomicReference.get();
                if (list != null) {
                    return list;
                }
                zzfiVarZzip = zzge().zzip();
                str = "Timed out waiting for get user properties";
            }
        }
        zzfiVarZzip.log(str);
        return Collections.emptyList();
    }

    public final String zzja() {
        return this.zzant.get();
    }

    public final Boolean zzjx() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) zzgd().zza(atomicReference, 15000L, "boolean test flag value", new zzhl(this, atomicReference));
    }

    public final Long zzjy() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzgd().zza(atomicReference, 15000L, "long test flag value", new zzhw(this, atomicReference));
    }

    public final Integer zzjz() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzgd().zza(atomicReference, 15000L, "int test flag value", new zzhx(this, atomicReference));
    }

    public final Double zzka() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzgd().zza(atomicReference, 15000L, "double test flag value", new zzhy(this, atomicReference));
    }

    public final void zzkb() {
        zzab();
        zzch();
        if (this.zzacw.zzjv()) {
            zzfx().zzkb();
            this.zzanu = false;
            String strZzjd = zzgf().zzjd();
            if (TextUtils.isEmpty(strZzjd)) {
                return;
            }
            zzfw().zzch();
            if (strZzjd.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strZzjd);
            logEvent("auto", "_ou", bundle);
        }
    }

    public final void zzb(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        zzab();
        zzch();
        Preconditions.checkNotNull(conditionalUserProperty);
        Preconditions.checkNotEmpty(conditionalUserProperty.mName);
        Preconditions.checkNotEmpty(conditionalUserProperty.mOrigin);
        Preconditions.checkNotNull(conditionalUserProperty.mValue);
        if (!this.zzacw.isEnabled()) {
            zzge().zzis().log("Conditional property not sent since Firebase Analytics is disabled");
            return;
        }
        zzjx zzjxVar = new zzjx(conditionalUserProperty.mName, conditionalUserProperty.mTriggeredTimestamp, conditionalUserProperty.mValue, conditionalUserProperty.mOrigin);
        try {
            zzeu zzeuVarZza = zzgb().zza(conditionalUserProperty.mTriggeredEventName, conditionalUserProperty.mTriggeredEventParams, conditionalUserProperty.mOrigin, 0L, true, false);
            zzfx().zzd(new zzed(conditionalUserProperty.mAppId, conditionalUserProperty.mOrigin, zzjxVar, conditionalUserProperty.mCreationTimestamp, false, conditionalUserProperty.mTriggerEventName, zzgb().zza(conditionalUserProperty.mTimedOutEventName, conditionalUserProperty.mTimedOutEventParams, conditionalUserProperty.mOrigin, 0L, true, false), conditionalUserProperty.mTriggerTimeout, zzeuVarZza, conditionalUserProperty.mTimeToLive, zzgb().zza(conditionalUserProperty.mExpiredEventName, conditionalUserProperty.mExpiredEventParams, conditionalUserProperty.mOrigin, 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void zzb(String str, String str2, long j16, Bundle bundle, boolean z16, boolean z17, boolean z18, String str3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String[] strArr;
        Bundle bundle2;
        int length;
        long j17;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(bundle);
        zzab();
        zzch();
        if (!this.zzacw.isEnabled()) {
            zzge().zzis().log("Event not sent since app measurement is disabled");
            return;
        }
        if (!this.zzans) {
            this.zzans = true;
            try {
                try {
                    Class.forName("com.google.android.gms.tagmanager.TagManagerService").getDeclaredMethod("initialize", Context.class).invoke(null, getContext());
                } catch (Exception e16) {
                    zzge().zzip().zzg("Failed to invoke Tag Manager's initialize() method", e16);
                }
            } catch (ClassNotFoundException unused) {
                zzge().zzir().log("Tag Manager is not found and thus will not be used");
            }
        }
        if (z18 && !"_iap".equals(str2)) {
            zzka zzkaVarZzgb = this.zzacw.zzgb();
            int i16 = 2;
            if (zzkaVarZzgb.zzq("event", str2)) {
                if (!zzkaVarZzgb.zza("event", AppMeasurement.Event.zzacx, str2)) {
                    i16 = 13;
                } else if (zzkaVarZzgb.zza("event", 40, str2)) {
                    i16 = 0;
                }
            }
            if (i16 != 0) {
                zzge().zzio().zzg("Invalid public event name. Event will not be logged (FE)", zzga().zzbj(str2));
                this.zzacw.zzgb();
                this.zzacw.zzgb().zza(i16, "_ev", zzka.zza(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
        }
        zzie zzieVarZzkc = zzfy().zzkc();
        if (zzieVarZzkc != null && !bundle.containsKey("_sc")) {
            zzieVarZzkc.zzaok = true;
        }
        zzif.zza(zzieVarZzkc, bundle, z16 && z18);
        boolean zEquals = "am".equals(str);
        boolean zZzci = zzka.zzci(str2);
        if (!z16 || this.zzanq == null || zZzci || zEquals) {
            if (this.zzacw.zzjv()) {
                int iZzcd = zzgb().zzcd(str2);
                if (iZzcd != 0) {
                    zzge().zzio().zzg("Invalid event name. Event will not be logged (FE)", zzga().zzbj(str2));
                    zzgb();
                    this.zzacw.zzgb().zza(str3, iZzcd, "_ev", zzka.zza(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
                List<String> listListOf = CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
                Bundle bundleZza = zzgb().zza(str2, bundle, listListOf, z18, true);
                zzie zzieVar = (bundleZza != null && bundleZza.containsKey("_sc") && bundleZza.containsKey("_si")) ? new zzie(bundleZza.getString("_sn"), bundleZza.getString("_sc"), Long.valueOf(bundleZza.getLong("_si")).longValue()) : null;
                if (zzieVar != null) {
                    zzieVarZzkc = zzieVar;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(bundleZza);
                long jNextLong = zzgb().zzlc().nextLong();
                String[] strArr2 = (String[]) bundleZza.keySet().toArray(new String[bundle.size()]);
                Arrays.sort(strArr2);
                int length2 = strArr2.length;
                int i17 = 0;
                int i18 = 0;
                while (i18 < length2) {
                    String str4 = strArr2[i18];
                    Object obj = bundleZza.get(str4);
                    zzgb();
                    Bundle[] bundleArrZze = zzka.zze(obj);
                    if (bundleArrZze != null) {
                        String str5 = "_eid";
                        bundleZza.putInt(str4, bundleArrZze.length);
                        int i19 = 0;
                        while (i19 < bundleArrZze.length) {
                            Bundle bundle3 = bundleArrZze[i19];
                            int i26 = i19;
                            zzif.zza(zzieVarZzkc, bundle3, true);
                            String str6 = str5;
                            long j18 = jNextLong;
                            Bundle bundleZza2 = zzgb().zza("_ep", bundle3, listListOf, z18, false);
                            bundleZza2.putString("_en", str2);
                            bundleZza2.putLong(str6, j18);
                            bundleZza2.putString("_gn", str4);
                            bundleZza2.putInt("_ll", bundleArrZze.length);
                            bundleZza2.putInt("_i", i26);
                            arrayList.add(bundleZza2);
                            bundleZza = bundleZza;
                            strArr2 = strArr2;
                            str5 = str6;
                            jNextLong = j18;
                            i17 = i17;
                            i19 = i26 + 1;
                        }
                        j17 = jNextLong;
                        strArr = strArr2;
                        bundle2 = bundleZza;
                        length = bundleArrZze.length + i17;
                    } else {
                        strArr = strArr2;
                        bundle2 = bundleZza;
                        length = i17;
                        j17 = jNextLong;
                    }
                    i18++;
                    bundleZza = bundle2;
                    strArr2 = strArr;
                    i17 = length;
                    jNextLong = j17;
                }
                Bundle bundle4 = bundleZza;
                long j19 = jNextLong;
                int i27 = i17;
                if (i27 != 0) {
                    bundle4.putLong("_eid", j19);
                    bundle4.putInt("_epc", i27);
                }
                int i28 = 0;
                while (i28 < arrayList.size()) {
                    Bundle bundleZzd = (Bundle) arrayList.get(i28);
                    String str7 = i28 != 0 ? "_ep" : str2;
                    bundleZzd.putString("_o", str);
                    if (z17) {
                        bundleZzd = zzgb().zzd(bundleZzd);
                    }
                    Bundle bundle5 = bundleZzd;
                    zzge().zzis().zze("Logging event (FE)", zzga().zzbj(str2), zzga().zzb(bundle5));
                    zzfx().zzb(new zzeu(str7, new zzer(bundle5), str, j16), str3);
                    if (!zEquals) {
                        Iterator<AppMeasurement.OnEventListener> it = this.zzanr.iterator();
                        while (it.hasNext()) {
                            it.next().onEvent(str, str2, new Bundle(bundle5), j16);
                        }
                    }
                    i28++;
                }
                if (zzfy().zzkc() == null || !AppMeasurement.Event.APP_EXCEPTION.equals(str2)) {
                    return;
                }
                zzgc().zzl(true);
                return;
            }
            return;
        }
        zzge().zzis().zze("Passing event to registered event handler (FE)", zzga().zzbj(str2), zzga().zzb(bundle));
        this.zzanq.interceptEvent(str, str2, bundle, j16);
    }

    private final void zza(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        long jCurrentTimeMillis = zzbt().currentTimeMillis();
        Preconditions.checkNotNull(conditionalUserProperty);
        Preconditions.checkNotEmpty(conditionalUserProperty.mName);
        Preconditions.checkNotEmpty(conditionalUserProperty.mOrigin);
        Preconditions.checkNotNull(conditionalUserProperty.mValue);
        conditionalUserProperty.mCreationTimestamp = jCurrentTimeMillis;
        String str = conditionalUserProperty.mName;
        Object obj = conditionalUserProperty.mValue;
        if (zzgb().zzcf(str) != 0) {
            zzge().zzim().zzg("Invalid conditional user property name", zzga().zzbl(str));
            return;
        }
        if (zzgb().zzi(str, obj) != 0) {
            zzge().zzim().zze("Invalid conditional user property value", zzga().zzbl(str), obj);
            return;
        }
        Object objZzj = zzgb().zzj(str, obj);
        if (objZzj == null) {
            zzge().zzim().zze("Unable to normalize conditional user property value", zzga().zzbl(str), obj);
            return;
        }
        conditionalUserProperty.mValue = objZzj;
        long j16 = conditionalUserProperty.mTriggerTimeout;
        if (!TextUtils.isEmpty(conditionalUserProperty.mTriggerEventName) && (j16 > 15552000000L || j16 < 1)) {
            zzge().zzim().zze("Invalid conditional user property timeout", zzga().zzbl(str), Long.valueOf(j16));
            return;
        }
        long j17 = conditionalUserProperty.mTimeToLive;
        if (j17 > 15552000000L || j17 < 1) {
            zzge().zzim().zze("Invalid conditional user property time to live", zzga().zzbl(str), Long.valueOf(j17));
        } else {
            zzgd().zzc(new zzhr(this, conditionalUserProperty));
        }
    }

    private final void zza(String str, String str2, long j16, Bundle bundle, boolean z16, boolean z17, boolean z18, String str3) {
        Bundle bundle2;
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            Bundle bundle3 = new Bundle(bundle);
            for (String str4 : bundle3.keySet()) {
                Object obj = bundle3.get(str4);
                if (obj instanceof Bundle) {
                    bundle3.putBundle(str4, new Bundle((Bundle) obj));
                } else {
                    int i16 = 0;
                    if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        while (i16 < parcelableArr.length) {
                            if (parcelableArr[i16] instanceof Bundle) {
                                parcelableArr[i16] = new Bundle((Bundle) parcelableArr[i16]);
                            }
                            i16++;
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        while (i16 < arrayList.size()) {
                            Object obj2 = arrayList.get(i16);
                            if (obj2 instanceof Bundle) {
                                arrayList.set(i16, new Bundle((Bundle) obj2));
                            }
                            i16++;
                        }
                    }
                }
            }
            bundle2 = bundle3;
        }
        zzgd().zzc(new zzic(this, str, str2, j16, bundle2, z16, z17, z18, str3));
    }

    private final void zza(String str, String str2, long j16, Object obj) {
        zzgd().zzc(new zzhm(this, str, str2, obj, j16));
    }

    public final void zza(String str, String str2, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        zzab();
        zzb(str, str2, zzbt().currentTimeMillis(), bundle, true, this.zzanq == null || zzka.zzci(str2), false, null);
    }

    public final void zza(String str, String str2, Bundle bundle, long j16) {
        zza(str, str2, j16, bundle, false, true, true, null);
    }

    public final void zza(String str, String str2, Bundle bundle, boolean z16) {
        zza(str, str2, bundle, true, this.zzanq == null || zzka.zzci(str2), true, null);
    }

    private final void zza(String str, String str2, Bundle bundle, boolean z16, boolean z17, boolean z18, String str3) {
        zza(str, str2, zzbt().currentTimeMillis(), bundle, true, z17, z18, null);
    }

    public final void zza(String str, String str2, Object obj, long j16) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzab();
        zzch();
        if (!this.zzacw.isEnabled()) {
            zzge().zzis().log("User property not set since app measurement is disabled");
        } else if (this.zzacw.zzjv()) {
            zzge().zzis().zze("Setting user property (FE)", zzga().zzbj(str2), obj);
            zzfx().zzb(new zzjx(str2, j16, obj, str));
        }
    }

    private final void zza(String str, String str2, String str3, Bundle bundle) {
        long jCurrentTimeMillis = zzbt().currentTimeMillis();
        Preconditions.checkNotEmpty(str2);
        AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
        conditionalUserProperty.mAppId = str;
        conditionalUserProperty.mName = str2;
        conditionalUserProperty.mCreationTimestamp = jCurrentTimeMillis;
        if (str3 != null) {
            conditionalUserProperty.mExpiredEventName = str3;
            conditionalUserProperty.mExpiredEventParams = bundle;
        }
        zzgd().zzc(new zzhs(this, conditionalUserProperty));
    }
}
