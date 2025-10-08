package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkn extends zzaby<zzkn> {
    private static volatile zzkn[] zzasz;
    public zzko[] zzata = zzko.zzlm();
    public String name = null;
    public Long zzatb = null;
    public Long zzatc = null;
    public Integer count = null;

    public zzkn() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkn[] zzll() {
        if (zzasz == null) {
            synchronized (zzacc.zzbxg) {
                if (zzasz == null) {
                    zzasz = new zzkn[0];
                }
            }
        }
        return zzasz;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkn)) {
            return false;
        }
        zzkn zzknVar = (zzkn) obj;
        if (!zzacc.equals(this.zzata, zzknVar.zzata)) {
            return false;
        }
        String str = this.name;
        if (str == null) {
            if (zzknVar.name != null) {
                return false;
            }
        } else if (!str.equals(zzknVar.name)) {
            return false;
        }
        Long l16 = this.zzatb;
        if (l16 == null) {
            if (zzknVar.zzatb != null) {
                return false;
            }
        } else if (!l16.equals(zzknVar.zzatb)) {
            return false;
        }
        Long l17 = this.zzatc;
        if (l17 == null) {
            if (zzknVar.zzatc != null) {
                return false;
            }
        } else if (!l17.equals(zzknVar.zzatc)) {
            return false;
        }
        Integer num = this.count;
        if (num == null) {
            if (zzknVar.count != null) {
                return false;
            }
        } else if (!num.equals(zzknVar.count)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzknVar.zzbww);
        }
        zzaca zzacaVar2 = zzknVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        int iHashCode = ((-1033080013) + zzacc.hashCode(this.zzata)) * 31;
        String str = this.name;
        int iHashCode2 = 0;
        int iHashCode3 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l16 = this.zzatb;
        int iHashCode4 = (iHashCode3 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.zzatc;
        int iHashCode5 = (iHashCode4 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Integer num = this.count;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode2 = this.zzbww.hashCode();
        }
        return iHashCode6 + iHashCode2;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        zzko[] zzkoVarArr = this.zzata;
        if (zzkoVarArr != null && zzkoVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                zzko[] zzkoVarArr2 = this.zzata;
                if (i16 >= zzkoVarArr2.length) {
                    break;
                }
                zzko zzkoVar = zzkoVarArr2[i16];
                if (zzkoVar != null) {
                    iZza += zzabw.zzb(1, zzkoVar);
                }
                i16++;
            }
        }
        String str = this.name;
        if (str != null) {
            iZza += zzabw.zzc(2, str);
        }
        Long l16 = this.zzatb;
        if (l16 != null) {
            iZza += zzabw.zzc(3, l16.longValue());
        }
        Long l17 = this.zzatc;
        if (l17 != null) {
            iZza += zzabw.zzc(4, l17.longValue());
        }
        Integer num = this.count;
        return num != null ? iZza + zzabw.zzf(5, num.intValue()) : iZza;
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
                zzko[] zzkoVarArr = this.zzata;
                int length = zzkoVarArr == null ? 0 : zzkoVarArr.length;
                int i16 = iZzb + length;
                zzko[] zzkoVarArr2 = new zzko[i16];
                if (length != 0) {
                    System.arraycopy(zzkoVarArr, 0, zzkoVarArr2, 0, length);
                }
                while (length < i16 - 1) {
                    zzko zzkoVar = new zzko();
                    zzkoVarArr2[length] = zzkoVar;
                    zzabvVar.zza(zzkoVar);
                    zzabvVar.zzuw();
                    length++;
                }
                zzko zzkoVar2 = new zzko();
                zzkoVarArr2[length] = zzkoVar2;
                zzabvVar.zza(zzkoVar2);
                this.zzata = zzkoVarArr2;
            } else if (iZzuw == 18) {
                this.name = zzabvVar.readString();
            } else if (iZzuw == 24) {
                this.zzatb = Long.valueOf(zzabvVar.zzuz());
            } else if (iZzuw == 32) {
                this.zzatc = Long.valueOf(zzabvVar.zzuz());
            } else if (iZzuw == 40) {
                this.count = Integer.valueOf(zzabvVar.zzuy());
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzko[] zzkoVarArr = this.zzata;
        if (zzkoVarArr != null && zzkoVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                zzko[] zzkoVarArr2 = this.zzata;
                if (i16 >= zzkoVarArr2.length) {
                    break;
                }
                zzko zzkoVar = zzkoVarArr2[i16];
                if (zzkoVar != null) {
                    zzabwVar.zza(1, zzkoVar);
                }
                i16++;
            }
        }
        String str = this.name;
        if (str != null) {
            zzabwVar.zzb(2, str);
        }
        Long l16 = this.zzatb;
        if (l16 != null) {
            zzabwVar.zzb(3, l16.longValue());
        }
        Long l17 = this.zzatc;
        if (l17 != null) {
            zzabwVar.zzb(4, l17.longValue());
        }
        Integer num = this.count;
        if (num != null) {
            zzabwVar.zze(5, num.intValue());
        }
        super.zza(zzabwVar);
    }
}
