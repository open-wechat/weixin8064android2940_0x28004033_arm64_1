package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkk extends zzaby<zzkk> {
    public Long zzasp = null;
    public String zzadm = null;
    private Integer zzasq = null;
    public zzkl[] zzasr = zzkl.zzlj();
    public zzkj[] zzass = zzkj.zzli();
    public zzkd[] zzast = zzkd.zzle();

    public zzkk() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkk)) {
            return false;
        }
        zzkk zzkkVar = (zzkk) obj;
        Long l16 = this.zzasp;
        if (l16 == null) {
            if (zzkkVar.zzasp != null) {
                return false;
            }
        } else if (!l16.equals(zzkkVar.zzasp)) {
            return false;
        }
        String str = this.zzadm;
        if (str == null) {
            if (zzkkVar.zzadm != null) {
                return false;
            }
        } else if (!str.equals(zzkkVar.zzadm)) {
            return false;
        }
        Integer num = this.zzasq;
        if (num == null) {
            if (zzkkVar.zzasq != null) {
                return false;
            }
        } else if (!num.equals(zzkkVar.zzasq)) {
            return false;
        }
        if (!zzacc.equals(this.zzasr, zzkkVar.zzasr) || !zzacc.equals(this.zzass, zzkkVar.zzass) || !zzacc.equals(this.zzast, zzkkVar.zzast)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkkVar.zzbww);
        }
        zzaca zzacaVar2 = zzkkVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Long l16 = this.zzasp;
        int iHashCode = 0;
        int iHashCode2 = ((-1033080106) + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str = this.zzadm;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.zzasq;
        int iHashCode4 = (((((((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + zzacc.hashCode(this.zzasr)) * 31) + zzacc.hashCode(this.zzass)) * 31) + zzacc.hashCode(this.zzast)) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode4 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Long l16 = this.zzasp;
        if (l16 != null) {
            iZza += zzabw.zzc(1, l16.longValue());
        }
        String str = this.zzadm;
        if (str != null) {
            iZza += zzabw.zzc(2, str);
        }
        Integer num = this.zzasq;
        if (num != null) {
            iZza += zzabw.zzf(3, num.intValue());
        }
        zzkl[] zzklVarArr = this.zzasr;
        int i16 = 0;
        if (zzklVarArr != null && zzklVarArr.length > 0) {
            int i17 = 0;
            while (true) {
                zzkl[] zzklVarArr2 = this.zzasr;
                if (i17 >= zzklVarArr2.length) {
                    break;
                }
                zzkl zzklVar = zzklVarArr2[i17];
                if (zzklVar != null) {
                    iZza += zzabw.zzb(4, zzklVar);
                }
                i17++;
            }
        }
        zzkj[] zzkjVarArr = this.zzass;
        if (zzkjVarArr != null && zzkjVarArr.length > 0) {
            int i18 = 0;
            while (true) {
                zzkj[] zzkjVarArr2 = this.zzass;
                if (i18 >= zzkjVarArr2.length) {
                    break;
                }
                zzkj zzkjVar = zzkjVarArr2[i18];
                if (zzkjVar != null) {
                    iZza += zzabw.zzb(5, zzkjVar);
                }
                i18++;
            }
        }
        zzkd[] zzkdVarArr = this.zzast;
        if (zzkdVarArr != null && zzkdVarArr.length > 0) {
            while (true) {
                zzkd[] zzkdVarArr2 = this.zzast;
                if (i16 >= zzkdVarArr2.length) {
                    break;
                }
                zzkd zzkdVar = zzkdVarArr2[i16];
                if (zzkdVar != null) {
                    iZza += zzabw.zzb(6, zzkdVar);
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
            if (iZzuw == 8) {
                this.zzasp = Long.valueOf(zzabvVar.zzuz());
            } else if (iZzuw == 18) {
                this.zzadm = zzabvVar.readString();
            } else if (iZzuw == 24) {
                this.zzasq = Integer.valueOf(zzabvVar.zzuy());
            } else if (iZzuw == 34) {
                int iZzb = zzach.zzb(zzabvVar, 34);
                zzkl[] zzklVarArr = this.zzasr;
                int length = zzklVarArr == null ? 0 : zzklVarArr.length;
                int i16 = iZzb + length;
                zzkl[] zzklVarArr2 = new zzkl[i16];
                if (length != 0) {
                    System.arraycopy(zzklVarArr, 0, zzklVarArr2, 0, length);
                }
                while (length < i16 - 1) {
                    zzkl zzklVar = new zzkl();
                    zzklVarArr2[length] = zzklVar;
                    zzabvVar.zza(zzklVar);
                    zzabvVar.zzuw();
                    length++;
                }
                zzkl zzklVar2 = new zzkl();
                zzklVarArr2[length] = zzklVar2;
                zzabvVar.zza(zzklVar2);
                this.zzasr = zzklVarArr2;
            } else if (iZzuw == 42) {
                int iZzb2 = zzach.zzb(zzabvVar, 42);
                zzkj[] zzkjVarArr = this.zzass;
                int length2 = zzkjVarArr == null ? 0 : zzkjVarArr.length;
                int i17 = iZzb2 + length2;
                zzkj[] zzkjVarArr2 = new zzkj[i17];
                if (length2 != 0) {
                    System.arraycopy(zzkjVarArr, 0, zzkjVarArr2, 0, length2);
                }
                while (length2 < i17 - 1) {
                    zzkj zzkjVar = new zzkj();
                    zzkjVarArr2[length2] = zzkjVar;
                    zzabvVar.zza(zzkjVar);
                    zzabvVar.zzuw();
                    length2++;
                }
                zzkj zzkjVar2 = new zzkj();
                zzkjVarArr2[length2] = zzkjVar2;
                zzabvVar.zza(zzkjVar2);
                this.zzass = zzkjVarArr2;
            } else if (iZzuw == 50) {
                int iZzb3 = zzach.zzb(zzabvVar, 50);
                zzkd[] zzkdVarArr = this.zzast;
                int length3 = zzkdVarArr == null ? 0 : zzkdVarArr.length;
                int i18 = iZzb3 + length3;
                zzkd[] zzkdVarArr2 = new zzkd[i18];
                if (length3 != 0) {
                    System.arraycopy(zzkdVarArr, 0, zzkdVarArr2, 0, length3);
                }
                while (length3 < i18 - 1) {
                    zzkd zzkdVar = new zzkd();
                    zzkdVarArr2[length3] = zzkdVar;
                    zzabvVar.zza(zzkdVar);
                    zzabvVar.zzuw();
                    length3++;
                }
                zzkd zzkdVar2 = new zzkd();
                zzkdVarArr2[length3] = zzkdVar2;
                zzabvVar.zza(zzkdVar2);
                this.zzast = zzkdVarArr2;
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Long l16 = this.zzasp;
        if (l16 != null) {
            zzabwVar.zzb(1, l16.longValue());
        }
        String str = this.zzadm;
        if (str != null) {
            zzabwVar.zzb(2, str);
        }
        Integer num = this.zzasq;
        if (num != null) {
            zzabwVar.zze(3, num.intValue());
        }
        zzkl[] zzklVarArr = this.zzasr;
        int i16 = 0;
        if (zzklVarArr != null && zzklVarArr.length > 0) {
            int i17 = 0;
            while (true) {
                zzkl[] zzklVarArr2 = this.zzasr;
                if (i17 >= zzklVarArr2.length) {
                    break;
                }
                zzkl zzklVar = zzklVarArr2[i17];
                if (zzklVar != null) {
                    zzabwVar.zza(4, zzklVar);
                }
                i17++;
            }
        }
        zzkj[] zzkjVarArr = this.zzass;
        if (zzkjVarArr != null && zzkjVarArr.length > 0) {
            int i18 = 0;
            while (true) {
                zzkj[] zzkjVarArr2 = this.zzass;
                if (i18 >= zzkjVarArr2.length) {
                    break;
                }
                zzkj zzkjVar = zzkjVarArr2[i18];
                if (zzkjVar != null) {
                    zzabwVar.zza(5, zzkjVar);
                }
                i18++;
            }
        }
        zzkd[] zzkdVarArr = this.zzast;
        if (zzkdVarArr != null && zzkdVarArr.length > 0) {
            while (true) {
                zzkd[] zzkdVarArr2 = this.zzast;
                if (i16 >= zzkdVarArr2.length) {
                    break;
                }
                zzkd zzkdVar = zzkdVarArr2[i16];
                if (zzkdVar != null) {
                    zzabwVar.zza(6, zzkdVar);
                }
                i16++;
            }
        }
        super.zza(zzabwVar);
    }
}
