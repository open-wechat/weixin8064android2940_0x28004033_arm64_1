package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkm extends zzaby<zzkm> {
    private static volatile zzkm[] zzasv;
    public Integer zzarl = null;
    public zzkr zzasw = null;
    public zzkr zzasx = null;
    public Boolean zzasy = null;

    public zzkm() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkm[] zzlk() {
        if (zzasv == null) {
            synchronized (zzacc.zzbxg) {
                if (zzasv == null) {
                    zzasv = new zzkm[0];
                }
            }
        }
        return zzasv;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkm)) {
            return false;
        }
        zzkm zzkmVar = (zzkm) obj;
        Integer num = this.zzarl;
        if (num == null) {
            if (zzkmVar.zzarl != null) {
                return false;
            }
        } else if (!num.equals(zzkmVar.zzarl)) {
            return false;
        }
        zzkr zzkrVar = this.zzasw;
        if (zzkrVar == null) {
            if (zzkmVar.zzasw != null) {
                return false;
            }
        } else if (!zzkrVar.equals(zzkmVar.zzasw)) {
            return false;
        }
        zzkr zzkrVar2 = this.zzasx;
        if (zzkrVar2 == null) {
            if (zzkmVar.zzasx != null) {
                return false;
            }
        } else if (!zzkrVar2.equals(zzkmVar.zzasx)) {
            return false;
        }
        Boolean bool = this.zzasy;
        if (bool == null) {
            if (zzkmVar.zzasy != null) {
                return false;
            }
        } else if (!bool.equals(zzkmVar.zzasy)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkmVar.zzbww);
        }
        zzaca zzacaVar2 = zzkmVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzarl;
        int iHashCode = 0;
        int iHashCode2 = (-1033080044) + (num == null ? 0 : num.hashCode());
        zzkr zzkrVar = this.zzasw;
        int iHashCode3 = (iHashCode2 * 31) + (zzkrVar == null ? 0 : zzkrVar.hashCode());
        zzkr zzkrVar2 = this.zzasx;
        int iHashCode4 = ((iHashCode3 * 31) + (zzkrVar2 == null ? 0 : zzkrVar2.hashCode())) * 31;
        Boolean bool = this.zzasy;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode5 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzarl;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        zzkr zzkrVar = this.zzasw;
        if (zzkrVar != null) {
            iZza += zzabw.zzb(2, zzkrVar);
        }
        zzkr zzkrVar2 = this.zzasx;
        if (zzkrVar2 != null) {
            iZza += zzabw.zzb(3, zzkrVar2);
        }
        Boolean bool = this.zzasy;
        if (bool == null) {
            return iZza;
        }
        bool.booleanValue();
        return iZza + zzabw.zzaq(4) + 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        zzkr zzkrVar;
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw != 8) {
                if (iZzuw == 18) {
                    if (this.zzasw == null) {
                        this.zzasw = new zzkr();
                    }
                    zzkrVar = this.zzasw;
                } else if (iZzuw == 26) {
                    if (this.zzasx == null) {
                        this.zzasx = new zzkr();
                    }
                    zzkrVar = this.zzasx;
                } else if (iZzuw == 32) {
                    this.zzasy = Boolean.valueOf(zzabvVar.zzux());
                } else if (!super.zza(zzabvVar, iZzuw)) {
                    return this;
                }
                zzabvVar.zza(zzkrVar);
            } else {
                this.zzarl = Integer.valueOf(zzabvVar.zzuy());
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Integer num = this.zzarl;
        if (num != null) {
            zzabwVar.zze(1, num.intValue());
        }
        zzkr zzkrVar = this.zzasw;
        if (zzkrVar != null) {
            zzabwVar.zza(2, zzkrVar);
        }
        zzkr zzkrVar2 = this.zzasx;
        if (zzkrVar2 != null) {
            zzabwVar.zza(3, zzkrVar2);
        }
        Boolean bool = this.zzasy;
        if (bool != null) {
            zzabwVar.zza(4, bool.booleanValue());
        }
        super.zza(zzabwVar);
    }
}
