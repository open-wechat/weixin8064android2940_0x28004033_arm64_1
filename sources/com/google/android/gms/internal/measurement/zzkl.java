package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkl extends zzaby<zzkl> {
    private static volatile zzkl[] zzasu;
    public String zzny = null;
    public String value = null;

    public zzkl() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkl[] zzlj() {
        if (zzasu == null) {
            synchronized (zzacc.zzbxg) {
                if (zzasu == null) {
                    zzasu = new zzkl[0];
                }
            }
        }
        return zzasu;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkl)) {
            return false;
        }
        zzkl zzklVar = (zzkl) obj;
        String str = this.zzny;
        if (str == null) {
            if (zzklVar.zzny != null) {
                return false;
            }
        } else if (!str.equals(zzklVar.zzny)) {
            return false;
        }
        String str2 = this.value;
        if (str2 == null) {
            if (zzklVar.value != null) {
                return false;
            }
        } else if (!str2.equals(zzklVar.value)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzklVar.zzbww);
        }
        zzaca zzacaVar2 = zzklVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        String str = this.zzny;
        int iHashCode = 0;
        int iHashCode2 = ((-1033080075) + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        String str = this.zzny;
        if (str != null) {
            iZza += zzabw.zzc(1, str);
        }
        String str2 = this.value;
        return str2 != null ? iZza + zzabw.zzc(2, str2) : iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 10) {
                this.zzny = zzabvVar.readString();
            } else if (iZzuw == 18) {
                this.value = zzabvVar.readString();
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        String str = this.zzny;
        if (str != null) {
            zzabwVar.zzb(1, str);
        }
        String str2 = this.value;
        if (str2 != null) {
            zzabwVar.zzb(2, str2);
        }
        super.zza(zzabwVar);
    }
}
