package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzkr extends zzaby<zzkr> {
    public long[] zzauk;
    public long[] zzaul;

    public zzkr() {
        long[] jArr = zzach.zzbxm;
        this.zzauk = jArr;
        this.zzaul = jArr;
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkr)) {
            return false;
        }
        zzkr zzkrVar = (zzkr) obj;
        if (!zzacc.equals(this.zzauk, zzkrVar.zzauk) || !zzacc.equals(this.zzaul, zzkrVar.zzaul)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkrVar.zzbww);
        }
        zzaca zzacaVar2 = zzkrVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        int iHashCode = ((((-1033079889) + zzacc.hashCode(this.zzauk)) * 31) + zzacc.hashCode(this.zzaul)) * 31;
        zzaca zzacaVar = this.zzbww;
        return iHashCode + ((zzacaVar == null || zzacaVar.isEmpty()) ? 0 : this.zzbww.hashCode());
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        long[] jArr;
        int iZza = super.zza();
        long[] jArr2 = this.zzauk;
        int i16 = 0;
        if (jArr2 != null && jArr2.length > 0) {
            int i17 = 0;
            int iZzao = 0;
            while (true) {
                jArr = this.zzauk;
                if (i17 >= jArr.length) {
                    break;
                }
                iZzao += zzabw.zzao(jArr[i17]);
                i17++;
            }
            iZza = iZza + iZzao + (jArr.length * 1);
        }
        long[] jArr3 = this.zzaul;
        if (jArr3 == null || jArr3.length <= 0) {
            return iZza;
        }
        int iZzao2 = 0;
        while (true) {
            long[] jArr4 = this.zzaul;
            if (i16 >= jArr4.length) {
                return iZza + iZzao2 + (jArr4.length * 1);
            }
            iZzao2 += zzabw.zzao(jArr4[i16]);
            i16++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        int iZzaf;
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw != 8) {
                if (iZzuw == 10) {
                    iZzaf = zzabvVar.zzaf(zzabvVar.zzuy());
                    int position = zzabvVar.getPosition();
                    int i16 = 0;
                    while (zzabvVar.zzvc() > 0) {
                        zzabvVar.zzuz();
                        i16++;
                    }
                    zzabvVar.zzam(position);
                    long[] jArr = this.zzauk;
                    int length = jArr == null ? 0 : jArr.length;
                    int i17 = i16 + length;
                    long[] jArr2 = new long[i17];
                    if (length != 0) {
                        System.arraycopy(jArr, 0, jArr2, 0, length);
                    }
                    while (length < i17) {
                        jArr2[length] = zzabvVar.zzuz();
                        length++;
                    }
                    this.zzauk = jArr2;
                } else if (iZzuw == 16) {
                    int iZzb = zzach.zzb(zzabvVar, 16);
                    long[] jArr3 = this.zzaul;
                    int length2 = jArr3 == null ? 0 : jArr3.length;
                    int i18 = iZzb + length2;
                    long[] jArr4 = new long[i18];
                    if (length2 != 0) {
                        System.arraycopy(jArr3, 0, jArr4, 0, length2);
                    }
                    while (length2 < i18 - 1) {
                        jArr4[length2] = zzabvVar.zzuz();
                        zzabvVar.zzuw();
                        length2++;
                    }
                    jArr4[length2] = zzabvVar.zzuz();
                    this.zzaul = jArr4;
                } else if (iZzuw == 18) {
                    iZzaf = zzabvVar.zzaf(zzabvVar.zzuy());
                    int position2 = zzabvVar.getPosition();
                    int i19 = 0;
                    while (zzabvVar.zzvc() > 0) {
                        zzabvVar.zzuz();
                        i19++;
                    }
                    zzabvVar.zzam(position2);
                    long[] jArr5 = this.zzaul;
                    int length3 = jArr5 == null ? 0 : jArr5.length;
                    int i26 = i19 + length3;
                    long[] jArr6 = new long[i26];
                    if (length3 != 0) {
                        System.arraycopy(jArr5, 0, jArr6, 0, length3);
                    }
                    while (length3 < i26) {
                        jArr6[length3] = zzabvVar.zzuz();
                        length3++;
                    }
                    this.zzaul = jArr6;
                } else if (!super.zza(zzabvVar, iZzuw)) {
                    return this;
                }
                zzabvVar.zzal(iZzaf);
            } else {
                int iZzb2 = zzach.zzb(zzabvVar, 8);
                long[] jArr7 = this.zzauk;
                int length4 = jArr7 == null ? 0 : jArr7.length;
                int i27 = iZzb2 + length4;
                long[] jArr8 = new long[i27];
                if (length4 != 0) {
                    System.arraycopy(jArr7, 0, jArr8, 0, length4);
                }
                while (length4 < i27 - 1) {
                    jArr8[length4] = zzabvVar.zzuz();
                    zzabvVar.zzuw();
                    length4++;
                }
                jArr8[length4] = zzabvVar.zzuz();
                this.zzauk = jArr8;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        long[] jArr = this.zzauk;
        int i16 = 0;
        if (jArr != null && jArr.length > 0) {
            int i17 = 0;
            while (true) {
                long[] jArr2 = this.zzauk;
                if (i17 >= jArr2.length) {
                    break;
                }
                zzabwVar.zza(1, jArr2[i17]);
                i17++;
            }
        }
        long[] jArr3 = this.zzaul;
        if (jArr3 != null && jArr3.length > 0) {
            while (true) {
                long[] jArr4 = this.zzaul;
                if (i16 >= jArr4.length) {
                    break;
                }
                zzabwVar.zza(2, jArr4[i16]);
                i16++;
            }
        }
        super.zza(zzabwVar);
    }
}
