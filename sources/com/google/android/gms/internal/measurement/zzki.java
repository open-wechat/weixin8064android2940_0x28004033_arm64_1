package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzki extends zzaby<zzki> {
    public Integer zzash = null;
    public String zzasi = null;
    public Boolean zzasj = null;
    public String[] zzask = zzach.zzbxq;

    public zzki() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzace
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzki zzb(zzabv zzabvVar) throws zzacd, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 8) {
                int position = zzabvVar.getPosition();
                try {
                    int iZzuy = zzabvVar.zzuy();
                    if (iZzuy < 0 || iZzuy > 6) {
                        StringBuilder sb6 = new StringBuilder(41);
                        sb6.append(iZzuy);
                        sb6.append(" is not a valid enum MatchType");
                        throw new IllegalArgumentException(sb6.toString());
                    }
                    this.zzash = Integer.valueOf(iZzuy);
                } catch (IllegalArgumentException unused) {
                    zzabvVar.zzam(position);
                    zza(zzabvVar, iZzuw);
                }
            } else if (iZzuw == 18) {
                this.zzasi = zzabvVar.readString();
            } else if (iZzuw == 24) {
                this.zzasj = Boolean.valueOf(zzabvVar.zzux());
            } else if (iZzuw == 34) {
                int iZzb = zzach.zzb(zzabvVar, 34);
                String[] strArr = this.zzask;
                int length = strArr == null ? 0 : strArr.length;
                int i16 = iZzb + length;
                String[] strArr2 = new String[i16];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i16 - 1) {
                    strArr2[length] = zzabvVar.readString();
                    zzabvVar.zzuw();
                    length++;
                }
                strArr2[length] = zzabvVar.readString();
                this.zzask = strArr2;
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzki)) {
            return false;
        }
        zzki zzkiVar = (zzki) obj;
        Integer num = this.zzash;
        if (num == null) {
            if (zzkiVar.zzash != null) {
                return false;
            }
        } else if (!num.equals(zzkiVar.zzash)) {
            return false;
        }
        String str = this.zzasi;
        if (str == null) {
            if (zzkiVar.zzasi != null) {
                return false;
            }
        } else if (!str.equals(zzkiVar.zzasi)) {
            return false;
        }
        Boolean bool = this.zzasj;
        if (bool == null) {
            if (zzkiVar.zzasj != null) {
                return false;
            }
        } else if (!bool.equals(zzkiVar.zzasj)) {
            return false;
        }
        if (!zzacc.equals(this.zzask, zzkiVar.zzask)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkiVar.zzbww);
        }
        zzaca zzacaVar2 = zzkiVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Integer num = this.zzash;
        int iHashCode = 0;
        int iIntValue = ((-1033080168) + (num == null ? 0 : num.intValue())) * 31;
        String str = this.zzasi;
        int iHashCode2 = (iIntValue + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.zzasj;
        int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + zzacc.hashCode(this.zzask)) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Integer num = this.zzash;
        if (num != null) {
            iZza += zzabw.zzf(1, num.intValue());
        }
        String str = this.zzasi;
        if (str != null) {
            iZza += zzabw.zzc(2, str);
        }
        Boolean bool = this.zzasj;
        if (bool != null) {
            bool.booleanValue();
            iZza += zzabw.zzaq(3) + 1;
        }
        String[] strArr = this.zzask;
        if (strArr == null || strArr.length <= 0) {
            return iZza;
        }
        int i16 = 0;
        int iZzfm = 0;
        int i17 = 0;
        while (true) {
            String[] strArr2 = this.zzask;
            if (i16 >= strArr2.length) {
                return iZza + iZzfm + (i17 * 1);
            }
            String str2 = strArr2[i16];
            if (str2 != null) {
                i17++;
                iZzfm += zzabw.zzfm(str2);
            }
            i16++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Integer num = this.zzash;
        if (num != null) {
            zzabwVar.zze(1, num.intValue());
        }
        String str = this.zzasi;
        if (str != null) {
            zzabwVar.zzb(2, str);
        }
        Boolean bool = this.zzasj;
        if (bool != null) {
            zzabwVar.zza(3, bool.booleanValue());
        }
        String[] strArr = this.zzask;
        if (strArr != null && strArr.length > 0) {
            int i16 = 0;
            while (true) {
                String[] strArr2 = this.zzask;
                if (i16 >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i16];
                if (str2 != null) {
                    zzabwVar.zzb(4, str2);
                }
                i16++;
            }
        }
        super.zza(zzabwVar);
    }
}
