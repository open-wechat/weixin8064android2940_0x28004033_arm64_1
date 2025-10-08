package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.Iterator;
import java.util.Map;
import t0.b;

/* loaded from: classes14.dex */
public final class zzdu extends zzhg {
    private final Map<String, Long> zzadf;
    private final Map<String, Integer> zzadg;
    private long zzadh;

    public zzdu(zzgl zzglVar) {
        super(zzglVar);
        this.zzadg = new b();
        this.zzadf = new b();
    }

    private final void zza(long j16, zzie zzieVar) {
        if (zzieVar == null) {
            zzge().zzit().log("Not logging ad exposure. No active activity");
            return;
        }
        if (j16 < 1000) {
            zzge().zzit().zzg("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j16));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j16);
        zzif.zza(zzieVar, bundle, true);
        zzfu().logEvent("am", "_xa", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl(long j16) {
        Iterator<String> it = this.zzadf.keySet().iterator();
        while (it.hasNext()) {
            this.zzadf.put(it.next(), Long.valueOf(j16));
        }
        if (this.zzadf.isEmpty()) {
            return;
        }
        this.zzadh = j16;
    }

    public final void beginAdUnitExposure(String str) {
        if (str == null || str.length() == 0) {
            zzge().zzim().log("Ad unit id must be a non-empty string");
        } else {
            zzgd().zzc(new zzdv(this, str, zzbt().elapsedRealtime()));
        }
    }

    public final void endAdUnitExposure(String str) {
        if (str == null || str.length() == 0) {
            zzge().zzim().log("Ad unit id must be a non-empty string");
        } else {
            zzgd().zzc(new zzdw(this, str, zzbt().elapsedRealtime()));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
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

    public final void zzk(long j16) {
        zzie zzieVarZzkc = zzfy().zzkc();
        for (String str : this.zzadf.keySet()) {
            zza(str, j16 - this.zzadf.get(str).longValue(), zzieVarZzkc);
        }
        if (!this.zzadf.isEmpty()) {
            zza(j16 - this.zzadh, zzieVarZzkc);
        }
        zzl(j16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(String str, long j16) {
        zzab();
        Preconditions.checkNotEmpty(str);
        Integer num = this.zzadg.get(str);
        if (num == null) {
            zzge().zzim().zzg("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        zzie zzieVarZzkc = zzfy().zzkc();
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            this.zzadg.put(str, Integer.valueOf(iIntValue));
            return;
        }
        this.zzadg.remove(str);
        Long l16 = this.zzadf.get(str);
        if (l16 == null) {
            zzge().zzim().log("First ad unit exposure time was never set");
        } else {
            long jLongValue = j16 - l16.longValue();
            this.zzadf.remove(str);
            zza(str, jLongValue, zzieVarZzkc);
        }
        if (this.zzadg.isEmpty()) {
            long j17 = this.zzadh;
            if (j17 == 0) {
                zzge().zzim().log("First ad exposure time was never set");
            } else {
                zza(j16 - j17, zzieVarZzkc);
                this.zzadh = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str, long j16) {
        zzab();
        Preconditions.checkNotEmpty(str);
        if (this.zzadg.isEmpty()) {
            this.zzadh = j16;
        }
        Integer num = this.zzadg.get(str);
        if (num != null) {
            this.zzadg.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (this.zzadg.size() >= 100) {
            zzge().zzip().log("Too many ads visible");
        } else {
            this.zzadg.put(str, 1);
            this.zzadf.put(str, Long.valueOf(j16));
        }
    }

    private final void zza(String str, long j16, zzie zzieVar) {
        if (zzieVar == null) {
            zzge().zzit().log("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j16 < 1000) {
            zzge().zzit().zzg("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j16));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j16);
        zzif.zza(zzieVar, bundle, true);
        zzfu().logEvent("am", "_xu", bundle);
    }
}
