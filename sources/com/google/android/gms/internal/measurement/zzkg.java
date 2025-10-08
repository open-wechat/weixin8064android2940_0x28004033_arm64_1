package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkg extends zzaby<zzkg> {
    public Integer zzarz = null;
    public Boolean zzasa = null;
    public String zzasb = null;
    public String zzasc = null;
    public String zzasd = null;

    public zzkg() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzace
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzkg zzb(zzabv zzabvVar) throws zzacd, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 8) {
                int position = zzabvVar.getPosition();
                try {
                    int iZzuy = zzabvVar.zzuy();
                    if (iZzuy < 0 || iZzuy > 4) {
                        StringBuilder sb6 = new StringBuilder(46);
                        sb6.append(iZzuy);
                        sb6.append(" is not a valid enum ComparisonType");
                        throw new IllegalArgumentException(sb6.toString());
                    }
                    this.zzarz = Integer.valueOf(iZzuy);
                } catch (IllegalArgumentException unused) {
                    zzabvVar.zzam(position);
                    zza(zzabvVar, iZzuw);
                }
            } else if (iZzuw == 16) {
                this.zzasa = Boolean.valueOf(zzabvVar.zzux());
            } else if (iZzuw == 26) {
                this.zzasb = zzabvVar.readString();
            } else if (iZzuw == 34) {
                this.zzasc = zzabvVar.readString();
            } else if (iZzuw == 42) {
                this.zzasd = zzabvVar.readString();
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkg)) {
            return false;
        }
        zzkg zzkgVar = (zzkg) obj;
        Integer num = this.zzarz;
        if (num == null) {
            if (zzkgVar.zzarz != null) {
                return false;
            }
        } else if (!num.equals(zzkgVar.zzarz)) {
            return false;
        }
        Boolean bool = this.zzasa;
        if (bool == null) {
            if (zzkgVar.zzasa != null) {
                return false;
            }
        } else if (!bool.equals(zzkgVar.zzasa)) {
            return false;
        }
        String str = this.zzasb;
        if (str == null) {
            if (zzkgVar.zzasb != null) {
                return false;
            }
        } else if (!str.equals(zzkgVar.zzasb)) {
            return false;
        }
        String str2 = this.zzasc;
        if (str2 == null) {
            if (zzkgVar.zzasc != null) {
                return false;
            }
        } else if (!str2.equals(zzkgVar.zzasc)) {
            return false;
        }
        String str3 = this.zzasd;
        if (str3 == null) {
            if (zzkgVar.zzasd != null) {
                return false;
            }
        } else if (!str3.equals(zzkgVar.zzasd)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkgVar.zzbww);
        }
        zzaca zzacaVar2 = zzkgVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzarz;
        int iHashCode = 0;
        int iIntValue = ((-1033080230) + (num == null ? 0 : num.intValue())) * 31;
        Boolean bool = this.zzasa;
        int iHashCode2 = (iIntValue + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.zzasb;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzasc;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzasd;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode5 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzarz;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        Boolean bool = this.zzasa;
        if (bool != null) {
            bool.booleanValue();
            iZza += zzabw.zzaq(2) + 1;
        }
        String str = this.zzasb;
        if (str != null) {
            iZza += zzabw.zzc(3, str);
        }
        String str2 = this.zzasc;
        if (str2 != null) {
            iZza += zzabw.zzc(4, str2);
        }
        String str3 = this.zzasd;
        return str3 != null ? iZza + zzabw.zzc(5, str3) : iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Integer num = this.zzarz;
        if (num != null) {
            zzabwVar.zze(1, num.intValue());
        }
        Boolean bool = this.zzasa;
        if (bool != null) {
            zzabwVar.zza(2, bool.booleanValue());
        }
        String str = this.zzasb;
        if (str != null) {
            zzabwVar.zzb(3, str);
        }
        String str2 = this.zzasc;
        if (str2 != null) {
            zzabwVar.zzb(4, str2);
        }
        String str3 = this.zzasd;
        if (str3 != null) {
            zzabwVar.zzb(5, str3);
        }
        super.zza(zzabwVar);
    }
}
