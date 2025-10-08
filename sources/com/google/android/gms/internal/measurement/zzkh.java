package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkh extends zzaby<zzkh> {
    private static volatile zzkh[] zzase;
    public Integer zzarp = null;
    public String zzasf = null;
    public zzkf zzasg = null;

    public zzkh() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkh[] zzlh() {
        if (zzase == null) {
            synchronized (zzacc.zzbxg) {
                if (zzase == null) {
                    zzase = new zzkh[0];
                }
            }
        }
        return zzase;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkh)) {
            return false;
        }
        zzkh zzkhVar = (zzkh) obj;
        Integer num = this.zzarp;
        if (num == null) {
            if (zzkhVar.zzarp != null) {
                return false;
            }
        } else if (!num.equals(zzkhVar.zzarp)) {
            return false;
        }
        String str = this.zzasf;
        if (str == null) {
            if (zzkhVar.zzasf != null) {
                return false;
            }
        } else if (!str.equals(zzkhVar.zzasf)) {
            return false;
        }
        zzkf zzkfVar = this.zzasg;
        if (zzkfVar == null) {
            if (zzkhVar.zzasg != null) {
                return false;
            }
        } else if (!zzkfVar.equals(zzkhVar.zzasg)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkhVar.zzbww);
        }
        zzaca zzacaVar2 = zzkhVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzarp;
        int iHashCode = 0;
        int iHashCode2 = ((-1033080199) + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.zzasf;
        int iHashCode3 = iHashCode2 + (str == null ? 0 : str.hashCode());
        zzkf zzkfVar = this.zzasg;
        int iHashCode4 = ((iHashCode3 * 31) + (zzkfVar == null ? 0 : zzkfVar.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode4 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzarp;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        String str = this.zzasf;
        if (str != null) {
            iZza += zzabw.zzc(2, str);
        }
        zzkf zzkfVar = this.zzasg;
        return zzkfVar != null ? iZza + zzabw.zzb(3, zzkfVar) : iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 8) {
                this.zzarp = Integer.valueOf(zzabvVar.zzuy());
            } else if (iZzuw == 18) {
                this.zzasf = zzabvVar.readString();
            } else if (iZzuw == 26) {
                if (this.zzasg == null) {
                    this.zzasg = new zzkf();
                }
                zzabvVar.zza(this.zzasg);
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Integer num = this.zzarp;
        if (num != null) {
            zzabwVar.zze(1, num.intValue());
        }
        String str = this.zzasf;
        if (str != null) {
            zzabwVar.zzb(2, str);
        }
        zzkf zzkfVar = this.zzasg;
        if (zzkfVar != null) {
            zzabwVar.zza(3, zzkfVar);
        }
        super.zza(zzabwVar);
    }
}
