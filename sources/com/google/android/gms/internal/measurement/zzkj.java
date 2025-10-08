package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkj extends zzaby<zzkj> {
    private static volatile zzkj[] zzasl;
    public String name = null;
    public Boolean zzasm = null;
    public Boolean zzasn = null;
    public Integer zzaso = null;

    public zzkj() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkj[] zzli() {
        if (zzasl == null) {
            synchronized (zzacc.zzbxg) {
                if (zzasl == null) {
                    zzasl = new zzkj[0];
                }
            }
        }
        return zzasl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkj)) {
            return false;
        }
        zzkj zzkjVar = (zzkj) obj;
        String str = this.name;
        if (str == null) {
            if (zzkjVar.name != null) {
                return false;
            }
        } else if (!str.equals(zzkjVar.name)) {
            return false;
        }
        Boolean bool = this.zzasm;
        if (bool == null) {
            if (zzkjVar.zzasm != null) {
                return false;
            }
        } else if (!bool.equals(zzkjVar.zzasm)) {
            return false;
        }
        Boolean bool2 = this.zzasn;
        if (bool2 == null) {
            if (zzkjVar.zzasn != null) {
                return false;
            }
        } else if (!bool2.equals(zzkjVar.zzasn)) {
            return false;
        }
        Integer num = this.zzaso;
        if (num == null) {
            if (zzkjVar.zzaso != null) {
                return false;
            }
        } else if (!num.equals(zzkjVar.zzaso)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkjVar.zzbww);
        }
        zzaca zzacaVar2 = zzkjVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = 0;
        int iHashCode2 = ((-1033080137) + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.zzasm;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.zzasn;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.zzaso;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode5 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        String str = this.name;
        if (str != null) {
            iZza += zzabw.zzc(1, str);
        }
        Boolean bool = this.zzasm;
        if (bool != null) {
            bool.booleanValue();
            iZza += zzabw.zzaq(2) + 1;
        }
        Boolean bool2 = this.zzasn;
        if (bool2 != null) {
            bool2.booleanValue();
            iZza += zzabw.zzaq(3) + 1;
        }
        Integer num = this.zzaso;
        return num != null ? iZza + zzabw.zzf(4, num.intValue()) : iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 10) {
                this.name = zzabvVar.readString();
            } else if (iZzuw == 16) {
                this.zzasm = Boolean.valueOf(zzabvVar.zzux());
            } else if (iZzuw == 24) {
                this.zzasn = Boolean.valueOf(zzabvVar.zzux());
            } else if (iZzuw == 32) {
                this.zzaso = Integer.valueOf(zzabvVar.zzuy());
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        String str = this.name;
        if (str != null) {
            zzabwVar.zzb(1, str);
        }
        Boolean bool = this.zzasm;
        if (bool != null) {
            zzabwVar.zza(2, bool.booleanValue());
        }
        Boolean bool2 = this.zzasn;
        if (bool2 != null) {
            zzabwVar.zza(3, bool2.booleanValue());
        }
        Integer num = this.zzaso;
        if (num != null) {
            zzabwVar.zze(4, num.intValue());
        }
        super.zza(zzabwVar);
    }
}
