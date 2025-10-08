package com.google.android.gms.internal.wearable;

import com.google.android.gms.internal.wearable.zzn;

/* loaded from: classes14.dex */
public abstract class zzn<M extends zzn<M>> extends zzt {
    protected zzp zzhc;

    @Override // com.google.android.gms.internal.wearable.zzt
    public /* synthetic */ Object clone() {
        zzn zznVar = (zzn) super.clone();
        zzr.zza(this, zznVar);
        return zznVar;
    }

    @Override // com.google.android.gms.internal.wearable.zzt
    public void zza(zzl zzlVar) throws zzm {
        if (this.zzhc == null) {
            return;
        }
        for (int i16 = 0; i16 < this.zzhc.size(); i16++) {
            this.zzhc.zzp(i16).zza(zzlVar);
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzt
    public int zzg() {
        if (this.zzhc == null) {
            return 0;
        }
        int iZzg = 0;
        for (int i16 = 0; i16 < this.zzhc.size(); i16++) {
            iZzg += this.zzhc.zzp(i16).zzg();
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.wearable.zzt
    /* renamed from: zzs */
    public final /* synthetic */ zzt clone() {
        return (zzn) clone();
    }

    public final boolean zza(zzk zzkVar, int i16) throws zzs {
        zzq zzqVarZzo;
        int position = zzkVar.getPosition();
        if (!zzkVar.zzd(i16)) {
            return false;
        }
        int i17 = i16 >>> 3;
        zzv zzvVar = new zzv(i16, zzkVar.zzb(position, zzkVar.getPosition() - position));
        zzp zzpVar = this.zzhc;
        if (zzpVar == null) {
            this.zzhc = new zzp();
            zzqVarZzo = null;
        } else {
            zzqVarZzo = zzpVar.zzo(i17);
        }
        if (zzqVarZzo == null) {
            zzqVarZzo = new zzq();
            this.zzhc.zza(i17, zzqVarZzo);
        }
        zzqVarZzo.zza(zzvVar);
        return true;
    }
}
