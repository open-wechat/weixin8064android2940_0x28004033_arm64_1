package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
public abstract class zzze {
    private static volatile boolean zzbrg;
    int zzbrd;
    private int zzbre;
    private boolean zzbrf;

    private zzze() {
        this.zzbrd = 100;
        this.zzbre = Integer.MAX_VALUE;
        this.zzbrf = false;
    }

    public static zzze zza(byte[] bArr, int i16, int i17, boolean z16) {
        zzzg zzzgVar = new zzzg(bArr, i16, i17);
        try {
            zzzgVar.zzaf(i17);
            return zzzgVar;
        } catch (zzzt e16) {
            throw new IllegalArgumentException(e16);
        }
    }

    public abstract int zzsz();
}
