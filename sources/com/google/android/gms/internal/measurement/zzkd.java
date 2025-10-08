package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkd extends zzaby<zzkd> {
    private static volatile zzkd[] zzark;
    public Integer zzarl = null;
    public zzkh[] zzarm = zzkh.zzlh();
    public zzke[] zzarn = zzke.zzlf();

    public zzkd() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzkd[] zzle() {
        if (zzark == null) {
            synchronized (zzacc.zzbxg) {
                if (zzark == null) {
                    zzark = new zzkd[0];
                }
            }
        }
        return zzark;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkd)) {
            return false;
        }
        zzkd zzkdVar = (zzkd) obj;
        Integer num = this.zzarl;
        if (num == null) {
            if (zzkdVar.zzarl != null) {
                return false;
            }
        } else if (!num.equals(zzkdVar.zzarl)) {
            return false;
        }
        if (!zzacc.equals(this.zzarm, zzkdVar.zzarm) || !zzacc.equals(this.zzarn, zzkdVar.zzarn)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkdVar.zzbww);
        }
        zzaca zzacaVar2 = zzkdVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzarl;
        int iHashCode = 0;
        int iHashCode2 = ((((((-1033080323) + (num == null ? 0 : num.hashCode())) * 31) + zzacc.hashCode(this.zzarm)) * 31) + zzacc.hashCode(this.zzarn)) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzarl;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        zzkh[] zzkhVarArr = this.zzarm;
        int i16 = 0;
        if (zzkhVarArr != null && zzkhVarArr.length > 0) {
            int i17 = 0;
            while (true) {
                zzkh[] zzkhVarArr2 = this.zzarm;
                if (i17 >= zzkhVarArr2.length) {
                    break;
                }
                zzkh zzkhVar = zzkhVarArr2[i17];
                if (zzkhVar != null) {
                    iZza += zzabw.zzb(2, zzkhVar);
                }
                i17++;
            }
        }
        zzke[] zzkeVarArr = this.zzarn;
        if (zzkeVarArr != null && zzkeVarArr.length > 0) {
            while (true) {
                zzke[] zzkeVarArr2 = this.zzarn;
                if (i16 >= zzkeVarArr2.length) {
                    break;
                }
                zzke zzkeVar = zzkeVarArr2[i16];
                if (zzkeVar != null) {
                    iZza += zzabw.zzb(3, zzkeVar);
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
                this.zzarl = Integer.valueOf(zzabvVar.zzuy());
            } else if (iZzuw == 18) {
                int iZzb = zzach.zzb(zzabvVar, 18);
                zzkh[] zzkhVarArr = this.zzarm;
                int length = zzkhVarArr == null ? 0 : zzkhVarArr.length;
                int i16 = iZzb + length;
                zzkh[] zzkhVarArr2 = new zzkh[i16];
                if (length != 0) {
                    System.arraycopy(zzkhVarArr, 0, zzkhVarArr2, 0, length);
                }
                while (length < i16 - 1) {
                    zzkh zzkhVar = new zzkh();
                    zzkhVarArr2[length] = zzkhVar;
                    zzabvVar.zza(zzkhVar);
                    zzabvVar.zzuw();
                    length++;
                }
                zzkh zzkhVar2 = new zzkh();
                zzkhVarArr2[length] = zzkhVar2;
                zzabvVar.zza(zzkhVar2);
                this.zzarm = zzkhVarArr2;
            } else if (iZzuw == 26) {
                int iZzb2 = zzach.zzb(zzabvVar, 26);
                zzke[] zzkeVarArr = this.zzarn;
                int length2 = zzkeVarArr == null ? 0 : zzkeVarArr.length;
                int i17 = iZzb2 + length2;
                zzke[] zzkeVarArr2 = new zzke[i17];
                if (length2 != 0) {
                    System.arraycopy(zzkeVarArr, 0, zzkeVarArr2, 0, length2);
                }
                while (length2 < i17 - 1) {
                    zzke zzkeVar = new zzke();
                    zzkeVarArr2[length2] = zzkeVar;
                    zzabvVar.zza(zzkeVar);
                    zzabvVar.zzuw();
                    length2++;
                }
                zzke zzkeVar2 = new zzke();
                zzkeVarArr2[length2] = zzkeVar2;
                zzabvVar.zza(zzkeVar2);
                this.zzarn = zzkeVarArr2;
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Integer num = this.zzarl;
        if (num != null) {
            zzabwVar.zze(1, num.intValue());
        }
        zzkh[] zzkhVarArr = this.zzarm;
        int i16 = 0;
        if (zzkhVarArr != null && zzkhVarArr.length > 0) {
            int i17 = 0;
            while (true) {
                zzkh[] zzkhVarArr2 = this.zzarm;
                if (i17 >= zzkhVarArr2.length) {
                    break;
                }
                zzkh zzkhVar = zzkhVarArr2[i17];
                if (zzkhVar != null) {
                    zzabwVar.zza(2, zzkhVar);
                }
                i17++;
            }
        }
        zzke[] zzkeVarArr = this.zzarn;
        if (zzkeVarArr != null && zzkeVarArr.length > 0) {
            while (true) {
                zzke[] zzkeVarArr2 = this.zzarn;
                if (i16 >= zzkeVarArr2.length) {
                    break;
                }
                zzke zzkeVar = zzkeVarArr2[i16];
                if (zzkeVar != null) {
                    zzabwVar.zza(3, zzkeVar);
                }
                i16++;
            }
        }
        super.zza(zzabwVar);
    }
}
