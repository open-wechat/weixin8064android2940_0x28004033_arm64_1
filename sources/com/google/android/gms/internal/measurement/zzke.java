package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzke extends zzaby<zzke> {
    private static volatile zzke[] zzaro;
    public Integer zzarp = null;
    public String zzarq = null;
    public zzkf[] zzarr = zzkf.zzlg();
    private Boolean zzars = null;
    public zzkg zzart = null;

    public zzke() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzke[] zzlf() {
        if (zzaro == null) {
            synchronized (zzacc.zzbxg) {
                if (zzaro == null) {
                    zzaro = new zzke[0];
                }
            }
        }
        return zzaro;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzke)) {
            return false;
        }
        zzke zzkeVar = (zzke) obj;
        Integer num = this.zzarp;
        if (num == null) {
            if (zzkeVar.zzarp != null) {
                return false;
            }
        } else if (!num.equals(zzkeVar.zzarp)) {
            return false;
        }
        String str = this.zzarq;
        if (str == null) {
            if (zzkeVar.zzarq != null) {
                return false;
            }
        } else if (!str.equals(zzkeVar.zzarq)) {
            return false;
        }
        if (!zzacc.equals(this.zzarr, zzkeVar.zzarr)) {
            return false;
        }
        Boolean bool = this.zzars;
        if (bool == null) {
            if (zzkeVar.zzars != null) {
                return false;
            }
        } else if (!bool.equals(zzkeVar.zzars)) {
            return false;
        }
        zzkg zzkgVar = this.zzart;
        if (zzkgVar == null) {
            if (zzkeVar.zzart != null) {
                return false;
            }
        } else if (!zzkgVar.equals(zzkeVar.zzart)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkeVar.zzbww);
        }
        zzaca zzacaVar2 = zzkeVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzarp;
        int iHashCode = 0;
        int iHashCode2 = ((-1033080292) + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.zzarq;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + zzacc.hashCode(this.zzarr)) * 31;
        Boolean bool = this.zzars;
        int iHashCode4 = iHashCode3 + (bool == null ? 0 : bool.hashCode());
        zzkg zzkgVar = this.zzart;
        int iHashCode5 = ((iHashCode4 * 31) + (zzkgVar == null ? 0 : zzkgVar.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode5 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzarp;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        String str = this.zzarq;
        if (str != null) {
            iZza += zzabw.zzc(2, str);
        }
        zzkf[] zzkfVarArr = this.zzarr;
        if (zzkfVarArr != null && zzkfVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                zzkf[] zzkfVarArr2 = this.zzarr;
                if (i16 >= zzkfVarArr2.length) {
                    break;
                }
                zzkf zzkfVar = zzkfVarArr2[i16];
                if (zzkfVar != null) {
                    iZza += zzabw.zzb(3, zzkfVar);
                }
                i16++;
            }
        }
        Boolean bool = this.zzars;
        if (bool != null) {
            bool.booleanValue();
            iZza += zzabw.zzaq(4) + 1;
        }
        zzkg zzkgVar = this.zzart;
        return zzkgVar != null ? iZza + zzabw.zzb(5, zzkgVar) : iZza;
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
                this.zzarq = zzabvVar.readString();
            } else if (iZzuw == 26) {
                int iZzb = zzach.zzb(zzabvVar, 26);
                zzkf[] zzkfVarArr = this.zzarr;
                int length = zzkfVarArr == null ? 0 : zzkfVarArr.length;
                int i16 = iZzb + length;
                zzkf[] zzkfVarArr2 = new zzkf[i16];
                if (length != 0) {
                    System.arraycopy(zzkfVarArr, 0, zzkfVarArr2, 0, length);
                }
                while (length < i16 - 1) {
                    zzkf zzkfVar = new zzkf();
                    zzkfVarArr2[length] = zzkfVar;
                    zzabvVar.zza(zzkfVar);
                    zzabvVar.zzuw();
                    length++;
                }
                zzkf zzkfVar2 = new zzkf();
                zzkfVarArr2[length] = zzkfVar2;
                zzabvVar.zza(zzkfVar2);
                this.zzarr = zzkfVarArr2;
            } else if (iZzuw == 32) {
                this.zzars = Boolean.valueOf(zzabvVar.zzux());
            } else if (iZzuw == 42) {
                if (this.zzart == null) {
                    this.zzart = new zzkg();
                }
                zzabvVar.zza(this.zzart);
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
        String str = this.zzarq;
        if (str != null) {
            zzabwVar.zzb(2, str);
        }
        zzkf[] zzkfVarArr = this.zzarr;
        if (zzkfVarArr != null && zzkfVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                zzkf[] zzkfVarArr2 = this.zzarr;
                if (i16 >= zzkfVarArr2.length) {
                    break;
                }
                zzkf zzkfVar = zzkfVarArr2[i16];
                if (zzkfVar != null) {
                    zzabwVar.zza(3, zzkfVar);
                }
                i16++;
            }
        }
        Boolean bool = this.zzars;
        if (bool != null) {
            zzabwVar.zza(4, bool.booleanValue());
        }
        zzkg zzkgVar = this.zzart;
        if (zzkgVar != null) {
            zzabwVar.zza(5, zzkgVar);
        }
        super.zza(zzabwVar);
    }
}
