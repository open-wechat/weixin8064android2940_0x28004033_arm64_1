package com.google.android.gms.internal.wearable;

import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class zzj extends zzn<zzj> {
    public byte[] zzgd = zzw.zzhy;
    public String zzge = "";
    public double zzgf = 0.0d;
    public float zzgg = 0.0f;
    public long zzgh = 0;
    public int zzgi = 0;
    public int zzgj = 0;
    public boolean zzgk = false;
    public zzh[] zzgl = zzh.zzh();
    public zzi[] zzgm = zzi.zzi();
    public String[] zzgn = zzw.zzhw;
    public long[] zzgo = zzw.zzhs;
    public float[] zzgp = zzw.zzht;
    public long zzgq = 0;

    public zzj() {
        this.zzhc = null;
        this.zzhl = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzj)) {
            return false;
        }
        zzj zzjVar = (zzj) obj;
        if (!Arrays.equals(this.zzgd, zzjVar.zzgd)) {
            return false;
        }
        String str = this.zzge;
        if (str == null) {
            if (zzjVar.zzge != null) {
                return false;
            }
        } else if (!str.equals(zzjVar.zzge)) {
            return false;
        }
        if (Double.doubleToLongBits(this.zzgf) != Double.doubleToLongBits(zzjVar.zzgf) || Float.floatToIntBits(this.zzgg) != Float.floatToIntBits(zzjVar.zzgg) || this.zzgh != zzjVar.zzgh || this.zzgi != zzjVar.zzgi || this.zzgj != zzjVar.zzgj || this.zzgk != zzjVar.zzgk || !zzr.equals(this.zzgl, zzjVar.zzgl) || !zzr.equals(this.zzgm, zzjVar.zzgm) || !zzr.equals(this.zzgn, zzjVar.zzgn) || !zzr.equals(this.zzgo, zzjVar.zzgo) || !zzr.equals(this.zzgp, zzjVar.zzgp) || this.zzgq != zzjVar.zzgq) {
            return false;
        }
        zzp zzpVar = this.zzhc;
        if (zzpVar != null && !zzpVar.isEmpty()) {
            return this.zzhc.equals(zzjVar.zzhc);
        }
        zzp zzpVar2 = zzjVar.zzhc;
        return zzpVar2 == null || zzpVar2.isEmpty();
    }

    public final int hashCode() {
        int iHashCode = (1588755251 + Arrays.hashCode(this.zzgd)) * 31;
        String str = this.zzge;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long jDoubleToLongBits = Double.doubleToLongBits(this.zzgf);
        int iFloatToIntBits = (((((iHashCode + iHashCode3) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + Float.floatToIntBits(this.zzgg)) * 31;
        long j16 = this.zzgh;
        int iHashCode4 = (((((((((((((((((iFloatToIntBits + ((int) (j16 ^ (j16 >>> 32)))) * 31) + this.zzgi) * 31) + this.zzgj) * 31) + (this.zzgk ? 1231 : 1237)) * 31) + zzr.hashCode(this.zzgl)) * 31) + zzr.hashCode(this.zzgm)) * 31) + zzr.hashCode(this.zzgn)) * 31) + zzr.hashCode(this.zzgo)) * 31) + zzr.hashCode(this.zzgp)) * 31;
        long j17 = this.zzgq;
        int i16 = (iHashCode4 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        zzp zzpVar = this.zzhc;
        if (zzpVar != null && !zzpVar.isEmpty()) {
            iHashCode2 = this.zzhc.hashCode();
        }
        return i16 + iHashCode2;
    }

    @Override // com.google.android.gms.internal.wearable.zzt
    public final /* synthetic */ zzt zza(zzk zzkVar) throws zzs {
        while (true) {
            int iZzj = zzkVar.zzj();
            switch (iZzj) {
                case 0:
                    return this;
                case 10:
                    this.zzgd = zzkVar.readBytes();
                    break;
                case 18:
                    this.zzge = zzkVar.readString();
                    break;
                case 25:
                    this.zzgf = Double.longBitsToDouble(zzkVar.zzn());
                    break;
                case 37:
                    this.zzgg = Float.intBitsToFloat(zzkVar.zzm());
                    break;
                case 40:
                    this.zzgh = zzkVar.zzl();
                    break;
                case 48:
                    this.zzgi = zzkVar.zzk();
                    break;
                case 56:
                    int iZzk = zzkVar.zzk();
                    this.zzgj = (-(iZzk & 1)) ^ (iZzk >>> 1);
                    break;
                case 64:
                    this.zzgk = zzkVar.zzk() != 0;
                    break;
                case 74:
                    int iZzb = zzw.zzb(zzkVar, 74);
                    zzh[] zzhVarArr = this.zzgl;
                    int length = zzhVarArr == null ? 0 : zzhVarArr.length;
                    int i16 = iZzb + length;
                    zzh[] zzhVarArr2 = new zzh[i16];
                    if (length != 0) {
                        System.arraycopy(zzhVarArr, 0, zzhVarArr2, 0, length);
                    }
                    while (length < i16 - 1) {
                        zzh zzhVar = new zzh();
                        zzhVarArr2[length] = zzhVar;
                        zzkVar.zza(zzhVar);
                        zzkVar.zzj();
                        length++;
                    }
                    zzh zzhVar2 = new zzh();
                    zzhVarArr2[length] = zzhVar2;
                    zzkVar.zza(zzhVar2);
                    this.zzgl = zzhVarArr2;
                    break;
                case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                    int iZzb2 = zzw.zzb(zzkVar, 82);
                    zzi[] zziVarArr = this.zzgm;
                    int length2 = zziVarArr == null ? 0 : zziVarArr.length;
                    int i17 = iZzb2 + length2;
                    zzi[] zziVarArr2 = new zzi[i17];
                    if (length2 != 0) {
                        System.arraycopy(zziVarArr, 0, zziVarArr2, 0, length2);
                    }
                    while (length2 < i17 - 1) {
                        zzi zziVar = new zzi();
                        zziVarArr2[length2] = zziVar;
                        zzkVar.zza(zziVar);
                        zzkVar.zzj();
                        length2++;
                    }
                    zzi zziVar2 = new zzi();
                    zziVarArr2[length2] = zziVar2;
                    zzkVar.zza(zziVar2);
                    this.zzgm = zziVarArr2;
                    break;
                case 90:
                    int iZzb3 = zzw.zzb(zzkVar, 90);
                    String[] strArr = this.zzgn;
                    int length3 = strArr == null ? 0 : strArr.length;
                    int i18 = iZzb3 + length3;
                    String[] strArr2 = new String[i18];
                    if (length3 != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length3);
                    }
                    while (length3 < i18 - 1) {
                        strArr2[length3] = zzkVar.readString();
                        zzkVar.zzj();
                        length3++;
                    }
                    strArr2[length3] = zzkVar.readString();
                    this.zzgn = strArr2;
                    break;
                case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                    int iZzb4 = zzw.zzb(zzkVar, 96);
                    long[] jArr = this.zzgo;
                    int length4 = jArr == null ? 0 : jArr.length;
                    int i19 = iZzb4 + length4;
                    long[] jArr2 = new long[i19];
                    if (length4 != 0) {
                        System.arraycopy(jArr, 0, jArr2, 0, length4);
                    }
                    while (length4 < i19 - 1) {
                        jArr2[length4] = zzkVar.zzl();
                        zzkVar.zzj();
                        length4++;
                    }
                    jArr2[length4] = zzkVar.zzl();
                    this.zzgo = jArr2;
                    break;
                case 98:
                    int iZze = zzkVar.zze(zzkVar.zzk());
                    int position = zzkVar.getPosition();
                    int i26 = 0;
                    while (zzkVar.zzp() > 0) {
                        zzkVar.zzl();
                        i26++;
                    }
                    zzkVar.zzg(position);
                    long[] jArr3 = this.zzgo;
                    int length5 = jArr3 == null ? 0 : jArr3.length;
                    int i27 = i26 + length5;
                    long[] jArr4 = new long[i27];
                    if (length5 != 0) {
                        System.arraycopy(jArr3, 0, jArr4, 0, length5);
                    }
                    while (length5 < i27) {
                        jArr4[length5] = zzkVar.zzl();
                        length5++;
                    }
                    this.zzgo = jArr4;
                    zzkVar.zzf(iZze);
                    break;
                case 104:
                    this.zzgq = zzkVar.zzl();
                    break;
                case 114:
                    int iZzk2 = zzkVar.zzk();
                    int iZze2 = zzkVar.zze(iZzk2);
                    int i28 = iZzk2 / 4;
                    float[] fArr = this.zzgp;
                    int length6 = fArr == null ? 0 : fArr.length;
                    int i29 = i28 + length6;
                    float[] fArr2 = new float[i29];
                    if (length6 != 0) {
                        System.arraycopy(fArr, 0, fArr2, 0, length6);
                    }
                    while (length6 < i29) {
                        fArr2[length6] = Float.intBitsToFloat(zzkVar.zzm());
                        length6++;
                    }
                    this.zzgp = fArr2;
                    zzkVar.zzf(iZze2);
                    break;
                case 117:
                    int iZzb5 = zzw.zzb(zzkVar, 117);
                    float[] fArr3 = this.zzgp;
                    int length7 = fArr3 == null ? 0 : fArr3.length;
                    int i36 = iZzb5 + length7;
                    float[] fArr4 = new float[i36];
                    if (length7 != 0) {
                        System.arraycopy(fArr3, 0, fArr4, 0, length7);
                    }
                    while (length7 < i36 - 1) {
                        fArr4[length7] = Float.intBitsToFloat(zzkVar.zzm());
                        zzkVar.zzj();
                        length7++;
                    }
                    fArr4[length7] = Float.intBitsToFloat(zzkVar.zzm());
                    this.zzgp = fArr4;
                    break;
                default:
                    if (!super.zza(zzkVar, iZzj)) {
                        return this;
                    }
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzn, com.google.android.gms.internal.wearable.zzt
    public final int zzg() {
        long[] jArr;
        int iZzg = super.zzg();
        if (!Arrays.equals(this.zzgd, zzw.zzhy)) {
            byte[] bArr = this.zzgd;
            iZzg += zzl.zzk(1) + zzl.zzm(bArr.length) + bArr.length;
        }
        String str = this.zzge;
        if (str != null && !str.equals("")) {
            iZzg += zzl.zzb(2, this.zzge);
        }
        if (Double.doubleToLongBits(this.zzgf) != Double.doubleToLongBits(0.0d)) {
            iZzg += zzl.zzk(3) + 8;
        }
        if (Float.floatToIntBits(this.zzgg) != Float.floatToIntBits(0.0f)) {
            iZzg += zzl.zzk(4) + 4;
        }
        long j16 = this.zzgh;
        if (j16 != 0) {
            iZzg += zzl.zzb(5, j16);
        }
        int i16 = this.zzgi;
        if (i16 != 0) {
            iZzg += zzl.zze(6, i16);
        }
        int i17 = this.zzgj;
        if (i17 != 0) {
            iZzg += zzl.zzk(7) + zzl.zzm(zzl.zzn(i17));
        }
        if (this.zzgk) {
            iZzg += zzl.zzk(8) + 1;
        }
        zzh[] zzhVarArr = this.zzgl;
        int i18 = 0;
        if (zzhVarArr != null && zzhVarArr.length > 0) {
            int i19 = 0;
            while (true) {
                zzh[] zzhVarArr2 = this.zzgl;
                if (i19 >= zzhVarArr2.length) {
                    break;
                }
                zzh zzhVar = zzhVarArr2[i19];
                if (zzhVar != null) {
                    iZzg += zzl.zzb(9, zzhVar);
                }
                i19++;
            }
        }
        zzi[] zziVarArr = this.zzgm;
        if (zziVarArr != null && zziVarArr.length > 0) {
            int i26 = 0;
            while (true) {
                zzi[] zziVarArr2 = this.zzgm;
                if (i26 >= zziVarArr2.length) {
                    break;
                }
                zzi zziVar = zziVarArr2[i26];
                if (zziVar != null) {
                    iZzg += zzl.zzb(10, zziVar);
                }
                i26++;
            }
        }
        String[] strArr = this.zzgn;
        if (strArr != null && strArr.length > 0) {
            int i27 = 0;
            int iZzg2 = 0;
            int i28 = 0;
            while (true) {
                String[] strArr2 = this.zzgn;
                if (i27 >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i27];
                if (str2 != null) {
                    i28++;
                    iZzg2 += zzl.zzg(str2);
                }
                i27++;
            }
            iZzg = iZzg + iZzg2 + (i28 * 1);
        }
        long[] jArr2 = this.zzgo;
        if (jArr2 != null && jArr2.length > 0) {
            int i29 = 0;
            while (true) {
                jArr = this.zzgo;
                if (i18 >= jArr.length) {
                    break;
                }
                long j17 = jArr[i18];
                i29 += (j17 & (-128)) == 0 ? 1 : (j17 & (-16384)) == 0 ? 2 : (j17 & (-2097152)) == 0 ? 3 : (j17 & (-268435456)) == 0 ? 4 : (j17 & (-34359738368L)) == 0 ? 5 : (j17 & (-4398046511104L)) == 0 ? 6 : (j17 & (-562949953421312L)) == 0 ? 7 : (j17 & (-72057594037927936L)) == 0 ? 8 : (j17 & Long.MIN_VALUE) == 0 ? 9 : 10;
                i18++;
            }
            iZzg = iZzg + i29 + (jArr.length * 1);
        }
        long j18 = this.zzgq;
        if (j18 != 0) {
            iZzg += zzl.zzb(13, j18);
        }
        float[] fArr = this.zzgp;
        return (fArr == null || fArr.length <= 0) ? iZzg : iZzg + (fArr.length * 4) + (fArr.length * 1);
    }

    @Override // com.google.android.gms.internal.wearable.zzn, com.google.android.gms.internal.wearable.zzt
    public final void zza(zzl zzlVar) throws zzm {
        if (!Arrays.equals(this.zzgd, zzw.zzhy)) {
            byte[] bArr = this.zzgd;
            zzlVar.zzf(1, 2);
            zzlVar.zzl(bArr.length);
            zzlVar.zzc(bArr);
        }
        String str = this.zzge;
        if (str != null && !str.equals("")) {
            zzlVar.zza(2, this.zzge);
        }
        if (Double.doubleToLongBits(this.zzgf) != Double.doubleToLongBits(0.0d)) {
            double d16 = this.zzgf;
            zzlVar.zzf(3, 1);
            zzlVar.zzb(Double.doubleToLongBits(d16));
        }
        if (Float.floatToIntBits(this.zzgg) != Float.floatToIntBits(0.0f)) {
            zzlVar.zza(4, this.zzgg);
        }
        long j16 = this.zzgh;
        if (j16 != 0) {
            zzlVar.zza(5, j16);
        }
        int i16 = this.zzgi;
        if (i16 != 0) {
            zzlVar.zzd(6, i16);
        }
        int i17 = this.zzgj;
        int i18 = 0;
        if (i17 != 0) {
            zzlVar.zzf(7, 0);
            zzlVar.zzl(zzl.zzn(i17));
        }
        boolean z16 = this.zzgk;
        if (z16) {
            zzlVar.zzf(8, 0);
            zzlVar.zza(z16 ? (byte) 1 : (byte) 0);
        }
        zzh[] zzhVarArr = this.zzgl;
        if (zzhVarArr != null && zzhVarArr.length > 0) {
            int i19 = 0;
            while (true) {
                zzh[] zzhVarArr2 = this.zzgl;
                if (i19 >= zzhVarArr2.length) {
                    break;
                }
                zzh zzhVar = zzhVarArr2[i19];
                if (zzhVar != null) {
                    zzlVar.zza(9, zzhVar);
                }
                i19++;
            }
        }
        zzi[] zziVarArr = this.zzgm;
        if (zziVarArr != null && zziVarArr.length > 0) {
            int i26 = 0;
            while (true) {
                zzi[] zziVarArr2 = this.zzgm;
                if (i26 >= zziVarArr2.length) {
                    break;
                }
                zzi zziVar = zziVarArr2[i26];
                if (zziVar != null) {
                    zzlVar.zza(10, zziVar);
                }
                i26++;
            }
        }
        String[] strArr = this.zzgn;
        if (strArr != null && strArr.length > 0) {
            int i27 = 0;
            while (true) {
                String[] strArr2 = this.zzgn;
                if (i27 >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i27];
                if (str2 != null) {
                    zzlVar.zza(11, str2);
                }
                i27++;
            }
        }
        long[] jArr = this.zzgo;
        if (jArr != null && jArr.length > 0) {
            int i28 = 0;
            while (true) {
                long[] jArr2 = this.zzgo;
                if (i28 >= jArr2.length) {
                    break;
                }
                zzlVar.zza(12, jArr2[i28]);
                i28++;
            }
        }
        long j17 = this.zzgq;
        if (j17 != 0) {
            zzlVar.zza(13, j17);
        }
        float[] fArr = this.zzgp;
        if (fArr != null && fArr.length > 0) {
            while (true) {
                float[] fArr2 = this.zzgp;
                if (i18 >= fArr2.length) {
                    break;
                }
                zzlVar.zza(14, fArr2[i18]);
                i18++;
            }
        }
        super.zza(zzlVar);
    }
}
