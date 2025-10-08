package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkf extends zzaby<zzkf> {
    private static volatile zzkf[] zzaru;
    public zzki zzarv = null;
    public zzkg zzarw = null;
    public Boolean zzarx = null;
    public String zzary = null;

    public zzkf() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkf[] zzlg() {
        if (zzaru == null) {
            synchronized (zzacc.zzbxg) {
                if (zzaru == null) {
                    zzaru = new zzkf[0];
                }
            }
        }
        return zzaru;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkf)) {
            return false;
        }
        zzkf zzkfVar = (zzkf) obj;
        zzki zzkiVar = this.zzarv;
        if (zzkiVar == null) {
            if (zzkfVar.zzarv != null) {
                return false;
            }
        } else if (!zzkiVar.equals(zzkfVar.zzarv)) {
            return false;
        }
        zzkg zzkgVar = this.zzarw;
        if (zzkgVar == null) {
            if (zzkfVar.zzarw != null) {
                return false;
            }
        } else if (!zzkgVar.equals(zzkfVar.zzarw)) {
            return false;
        }
        Boolean bool = this.zzarx;
        if (bool == null) {
            if (zzkfVar.zzarx != null) {
                return false;
            }
        } else if (!bool.equals(zzkfVar.zzarx)) {
            return false;
        }
        String str = this.zzary;
        if (str == null) {
            if (zzkfVar.zzary != null) {
                return false;
            }
        } else if (!str.equals(zzkfVar.zzary)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkfVar.zzbww);
        }
        zzaca zzacaVar2 = zzkfVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        zzki zzkiVar = this.zzarv;
        int iHashCode = 0;
        int iHashCode2 = (-1033080261) + (zzkiVar == null ? 0 : zzkiVar.hashCode());
        zzkg zzkgVar = this.zzarw;
        int iHashCode3 = ((iHashCode2 * 31) + (zzkgVar == null ? 0 : zzkgVar.hashCode())) * 31;
        Boolean bool = this.zzarx;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.zzary;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode5 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        zzki zzkiVar = this.zzarv;
        if (zzkiVar != null) {
            iZza += zzabw.zzb(1, zzkiVar);
        }
        zzkg zzkgVar = this.zzarw;
        if (zzkgVar != null) {
            iZza += zzabw.zzb(2, zzkgVar);
        }
        Boolean bool = this.zzarx;
        if (bool != null) {
            bool.booleanValue();
            iZza += zzabw.zzaq(3) + 1;
        }
        String str = this.zzary;
        return str != null ? iZza + zzabw.zzc(4, str) : iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        zzace zzaceVar;
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 10) {
                if (this.zzarv == null) {
                    this.zzarv = new zzki();
                }
                zzaceVar = this.zzarv;
            } else if (iZzuw == 18) {
                if (this.zzarw == null) {
                    this.zzarw = new zzkg();
                }
                zzaceVar = this.zzarw;
            } else if (iZzuw == 24) {
                this.zzarx = Boolean.valueOf(zzabvVar.zzux());
            } else if (iZzuw == 34) {
                this.zzary = zzabvVar.readString();
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
            zzabvVar.zza(zzaceVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzki zzkiVar = this.zzarv;
        if (zzkiVar != null) {
            zzabwVar.zza(1, zzkiVar);
        }
        zzkg zzkgVar = this.zzarw;
        if (zzkgVar != null) {
            zzabwVar.zza(2, zzkgVar);
        }
        Boolean bool = this.zzarx;
        if (bool != null) {
            zzabwVar.zza(3, bool.booleanValue());
        }
        String str = this.zzary;
        if (str != null) {
            zzabwVar.zzb(4, str);
        }
        super.zza(zzabwVar);
    }
}
