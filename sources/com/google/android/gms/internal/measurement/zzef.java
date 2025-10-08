package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes14.dex */
public final class zzef extends zzhg {
    private zzeh zzaet;
    private Boolean zzxz;

    public zzef(zzgl zzglVar) {
        super(zzglVar);
        this.zzaet = zzeg.zzaeu;
    }

    public static long zzhh() {
        return zzew.zzahl.get().longValue();
    }

    public static long zzhi() {
        return zzew.zzagl.get().longValue();
    }

    public static boolean zzhk() {
        return zzew.zzagh.get().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public final long zza(String str, zzex<Long> zzexVar) {
        if (str != null) {
            String strZze = this.zzaet.zze(str, zzexVar.getKey());
            if (!TextUtils.isEmpty(strZze)) {
                try {
                    return zzexVar.get(Long.valueOf(Long.parseLong(strZze))).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return zzexVar.get().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    public final int zzar(String str) {
        return zzb(str, zzew.zzagw);
    }

    public final Boolean zzas(String str) {
        Preconditions.checkNotEmpty(str);
        try {
            if (getContext().getPackageManager() == null) {
                zzge().zzim().log("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(getContext()).getApplicationInfo(getContext().getPackageName(), 128);
            if (applicationInfo == null) {
                zzge().zzim().log("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                zzge().zzim().log("Failed to load metadata: Metadata bundle is null");
                return null;
            }
            if (bundle.containsKey(str)) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean(str));
            }
            return null;
        } catch (PackageManager.NameNotFoundException e16) {
            zzge().zzim().zzg("Failed to load metadata: Package name not found", e16);
            return null;
        }
    }

    public final boolean zzat(String str) {
        return "1".equals(this.zzaet.zze(str, "gaia_collection_enabled"));
    }

    public final boolean zzau(String str) {
        return "1".equals(this.zzaet.zze(str, "measurement.event_sampling_enabled"));
    }

    public final boolean zzav(String str) {
        return zzd(str, zzew.zzahu);
    }

    public final boolean zzaw(String str) {
        return zzd(str, zzew.zzahw);
    }

    public final boolean zzax(String str) {
        return zzd(str, zzew.zzahx);
    }

    public final boolean zzay(String str) {
        return zzd(str, zzew.zzahy);
    }

    public final boolean zzaz(String str) {
        return zzd(str, zzew.zzahz);
    }

    public final int zzb(String str, zzex<Integer> zzexVar) {
        if (str != null) {
            String strZze = this.zzaet.zze(str, zzexVar.getKey());
            if (!TextUtils.isEmpty(strZze)) {
                try {
                    return zzexVar.get(Integer.valueOf(Integer.parseInt(strZze))).intValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return zzexVar.get().intValue();
    }

    public final boolean zzba(String str) {
        return zzd(str, zzew.zzaic);
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
    }

    public final double zzc(String str, zzex<Double> zzexVar) {
        if (str != null) {
            String strZze = this.zzaet.zze(str, zzexVar.getKey());
            if (!TextUtils.isEmpty(strZze)) {
                try {
                    return zzexVar.get(Double.valueOf(Double.parseDouble(strZze))).doubleValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return zzexVar.get().doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0002  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzd(java.lang.String r3, com.google.android.gms.internal.measurement.zzex<java.lang.Boolean> r4) {
        /*
            r2 = this;
            if (r3 != 0) goto Ld
        L2:
            java.lang.Object r3 = r4.get()
        L6:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        Ld:
            com.google.android.gms.internal.measurement.zzeh r0 = r2.zzaet
            java.lang.String r1 = r4.getKey()
            java.lang.String r3 = r0.zze(r3, r1)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L1e
            goto L2
        L1e:
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzef.zzd(java.lang.String, com.google.android.gms.internal.measurement.zzex):boolean");
    }

    public final boolean zzds() {
        if (this.zzxz == null) {
            synchronized (this) {
                if (this.zzxz == null) {
                    ApplicationInfo applicationInfo = getContext().getApplicationInfo();
                    String myProcessName = ProcessUtils.getMyProcessName();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.zzxz = Boolean.valueOf(str != null && str.equals(myProcessName));
                    }
                    if (this.zzxz == null) {
                        this.zzxz = Boolean.TRUE;
                        zzge().zzim().log("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.zzxz.booleanValue();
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

    public final boolean zzhg() {
        Boolean boolZzas = zzas("firebase_analytics_collection_deactivated");
        return boolZzas != null && boolZzas.booleanValue();
    }

    public final String zzhj() {
        zzfi zzfiVarZzim;
        String str;
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "debug.firebase.analytics.app", "");
        } catch (ClassNotFoundException e16) {
            e = e16;
            zzfiVarZzim = zzge().zzim();
            str = "Could not find SystemProperties class";
            zzfiVarZzim.zzg(str, e);
            return "";
        } catch (IllegalAccessException e17) {
            e = e17;
            zzfiVarZzim = zzge().zzim();
            str = "Could not access SystemProperties.get()";
            zzfiVarZzim.zzg(str, e);
            return "";
        } catch (NoSuchMethodException e18) {
            e = e18;
            zzfiVarZzim = zzge().zzim();
            str = "Could not find SystemProperties.get() method";
            zzfiVarZzim.zzg(str, e);
            return "";
        } catch (InvocationTargetException e19) {
            e = e19;
            zzfiVarZzim = zzge().zzim();
            str = "SystemProperties.get() threw an exception";
            zzfiVarZzim.zzg(str, e);
            return "";
        }
    }

    public final boolean zzhl() {
        return zzd(zzfv().zzah(), zzew.zzahp);
    }

    public final String zzhm() {
        String strZzah = zzfv().zzah();
        zzex<String> zzexVar = zzew.zzahq;
        return strZzah == null ? zzexVar.get() : zzexVar.get(this.zzaet.zze(strZzah, zzexVar.getKey()));
    }

    public final void zza(zzeh zzehVar) {
        this.zzaet = zzehVar;
    }
}
