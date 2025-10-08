package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class zzep {
    final String name;
    private final String origin;
    final long timestamp;
    final long zzafp;
    final zzer zzafq;
    final String zzti;

    public zzep(zzgl zzglVar, String str, String str2, String str3, long j16, long j17, Bundle bundle) {
        zzer zzerVar;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        this.zzti = str2;
        this.name = str3;
        this.origin = TextUtils.isEmpty(str) ? null : str;
        this.timestamp = j16;
        this.zzafp = j17;
        if (j17 != 0 && j17 > j16) {
            zzglVar.zzge().zzip().zzg("Event created with reverse previous/current timestamps. appId", zzfg.zzbm(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzerVar = new zzer(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    zzglVar.zzge().zzim().log("Param name can't be null");
                } else {
                    Object objZzh = zzglVar.zzgb().zzh(next, bundle2.get(next));
                    if (objZzh == null) {
                        zzglVar.zzge().zzip().zzg("Param value can't be null", zzglVar.zzga().zzbk(next));
                    } else {
                        zzglVar.zzgb().zza(bundle2, next, objZzh);
                    }
                }
                it.remove();
            }
            zzerVar = new zzer(bundle2);
        }
        this.zzafq = zzerVar;
    }

    public final String toString() {
        String str = this.zzti;
        String str2 = this.name;
        String strValueOf = String.valueOf(this.zzafq);
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(str2).length() + strValueOf.length());
        sb6.append("Event{appId='");
        sb6.append(str);
        sb6.append("', name='");
        sb6.append(str2);
        sb6.append("', params=");
        sb6.append(strValueOf);
        sb6.append('}');
        return sb6.toString();
    }

    public final zzep zza(zzgl zzglVar, long j16) {
        return new zzep(zzglVar, this.origin, this.zzti, this.name, this.timestamp, j16, this.zzafq);
    }

    private zzep(zzgl zzglVar, String str, String str2, String str3, long j16, long j17, zzer zzerVar) {
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzerVar);
        this.zzti = str2;
        this.name = str3;
        this.origin = TextUtils.isEmpty(str) ? null : str;
        this.timestamp = j16;
        this.zzafp = j17;
        if (j17 != 0 && j17 > j16) {
            zzglVar.zzge().zzip().zze("Event created with reverse previous/current timestamps. appId, name", zzfg.zzbm(str2), zzfg.zzbm(str3));
        }
        this.zzafq = zzerVar;
    }
}
