package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class zzyw implements Serializable, Iterable<Byte> {
    public static final zzyw zzbqx = new zzzc(zzzr.zzbsq);
    private static final zzza zzbqy;
    private int zzboc = 0;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        zzbqy = zzyv.zzsv() ? new zzzd(null) : new zzyy(null);
    }

    public static int zzb(int i16, int i17, int i18) {
        int i19 = i17 - i16;
        if ((i16 | i17 | i19 | (i18 - i17)) >= 0) {
            return i19;
        }
        if (i16 < 0) {
            StringBuilder sb6 = new StringBuilder(32);
            sb6.append("Beginning index: ");
            sb6.append(i16);
            sb6.append(" < 0");
            throw new IndexOutOfBoundsException(sb6.toString());
        }
        if (i17 < i16) {
            StringBuilder sb7 = new StringBuilder(66);
            sb7.append("Beginning index larger than ending index: ");
            sb7.append(i16);
            sb7.append(", ");
            sb7.append(i17);
            throw new IndexOutOfBoundsException(sb7.toString());
        }
        StringBuilder sb8 = new StringBuilder(37);
        sb8.append("End index: ");
        sb8.append(i17);
        sb8.append(" >= ");
        sb8.append(i18);
        throw new IndexOutOfBoundsException(sb8.toString());
    }

    public static zzyw zzfi(String str) {
        return new zzzc(str.getBytes(zzzr.UTF_8));
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZza = this.zzboc;
        if (iZza == 0) {
            int size = size();
            iZza = zza(size, 0, size);
            if (iZza == 0) {
                iZza = 1;
            }
            this.zzboc = iZza;
        }
        return iZza;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzyx(this);
    }

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int zza(int i16, int i17, int i18);

    public abstract byte zzae(int i16);

    public abstract zzyw zzb(int i16, int i17);

    public final int zzsx() {
        return this.zzboc;
    }
}
