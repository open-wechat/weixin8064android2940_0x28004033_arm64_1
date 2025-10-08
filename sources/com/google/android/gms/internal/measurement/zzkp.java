package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkp extends zzaby<zzkp> {
    public zzkq[] zzatf = zzkq.zzln();

    public zzkp() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkp)) {
            return false;
        }
        zzkp zzkpVar = (zzkp) obj;
        if (!zzacc.equals(this.zzatf, zzkpVar.zzatf)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkpVar.zzbww);
        }
        zzaca zzacaVar2 = zzkpVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        int iHashCode = ((-1033079951) + zzacc.hashCode(this.zzatf)) * 31;
        zzaca zzacaVar = this.zzbww;
        return iHashCode + ((zzacaVar == null || zzacaVar.isEmpty()) ? 0 : this.zzbww.hashCode());
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        zzkq[] zzkqVarArr = this.zzatf;
        if (zzkqVarArr != null && zzkqVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                zzkq[] zzkqVarArr2 = this.zzatf;
                if (i16 >= zzkqVarArr2.length) {
                    break;
                }
                zzkq zzkqVar = zzkqVarArr2[i16];
                if (zzkqVar != null) {
                    iZza += zzabw.zzb(1, zzkqVar);
                }
                i16++;
            }
        }
        return iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 10) {
                int iZzb = zzach.zzb(zzabvVar, 10);
                zzkq[] zzkqVarArr = this.zzatf;
                int length = zzkqVarArr == null ? 0 : zzkqVarArr.length;
                int i16 = iZzb + length;
                zzkq[] zzkqVarArr2 = new zzkq[i16];
                if (length != 0) {
                    System.arraycopy(zzkqVarArr, 0, zzkqVarArr2, 0, length);
                }
                while (length < i16 - 1) {
                    zzkq zzkqVar = new zzkq();
                    zzkqVarArr2[length] = zzkqVar;
                    zzabvVar.zza(zzkqVar);
                    zzabvVar.zzuw();
                    length++;
                }
                zzkq zzkqVar2 = new zzkq();
                zzkqVarArr2[length] = zzkqVar2;
                zzabvVar.zza(zzkqVar2);
                this.zzatf = zzkqVarArr2;
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) {
        zzkq[] zzkqVarArr = this.zzatf;
        if (zzkqVarArr != null && zzkqVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                zzkq[] zzkqVarArr2 = this.zzatf;
                if (i16 >= zzkqVarArr2.length) {
                    break;
                }
                zzkq zzkqVar = zzkqVarArr2[i16];
                if (zzkqVar != null) {
                    zzabwVar.zza(1, zzkqVar);
                }
                i16++;
            }
        }
        super.zza(zzabwVar);
    }
}
