package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
class zzzc extends zzzb {
    protected final byte[] zzbrc;

    public zzzc(byte[] bArr) {
        this.zzbrc = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzyw
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzyw) || size() != ((zzyw) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzzc)) {
            return obj.equals(this);
        }
        zzzc zzzcVar = (zzzc) obj;
        int iZzsx = zzsx();
        int iZzsx2 = zzzcVar.zzsx();
        if (iZzsx == 0 || iZzsx2 == 0 || iZzsx == iZzsx2) {
            return zza(zzzcVar, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzyw
    public int size() {
        return this.zzbrc.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzyw
    public final int zza(int i16, int i17, int i18) {
        return zzzr.zza(i16, this.zzbrc, zzsy(), i18);
    }

    @Override // com.google.android.gms.internal.measurement.zzyw
    public byte zzae(int i16) {
        return this.zzbrc[i16];
    }

    @Override // com.google.android.gms.internal.measurement.zzyw
    public final zzyw zzb(int i16, int i17) {
        int iZzb = zzyw.zzb(0, i17, size());
        return iZzb == 0 ? zzyw.zzbqx : new zzyz(this.zzbrc, zzsy(), iZzb);
    }

    public int zzsy() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzzb
    public final boolean zza(zzyw zzywVar, int i16, int i17) {
        if (i17 > zzywVar.size()) {
            int size = size();
            StringBuilder sb6 = new StringBuilder(40);
            sb6.append("Length too large: ");
            sb6.append(i17);
            sb6.append(size);
            throw new IllegalArgumentException(sb6.toString());
        }
        if (i17 > zzywVar.size()) {
            int size2 = zzywVar.size();
            StringBuilder sb7 = new StringBuilder(59);
            sb7.append("Ran off end of other: 0, ");
            sb7.append(i17);
            sb7.append(", ");
            sb7.append(size2);
            throw new IllegalArgumentException(sb7.toString());
        }
        if (!(zzywVar instanceof zzzc)) {
            return zzywVar.zzb(0, i17).equals(zzb(0, i17));
        }
        zzzc zzzcVar = (zzzc) zzywVar;
        byte[] bArr = this.zzbrc;
        byte[] bArr2 = zzzcVar.zzbrc;
        int iZzsy = zzsy() + i17;
        int iZzsy2 = zzsy();
        int iZzsy3 = zzzcVar.zzsy();
        while (iZzsy2 < iZzsy) {
            if (bArr[iZzsy2] != bArr2[iZzsy3]) {
                return false;
            }
            iZzsy2++;
            iZzsy3++;
        }
        return true;
    }
}
