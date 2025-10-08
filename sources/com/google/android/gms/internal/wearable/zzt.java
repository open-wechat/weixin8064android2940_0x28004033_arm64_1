package com.google.android.gms.internal.wearable;

import java.io.IOException;

/* loaded from: classes14.dex */
public abstract class zzt {
    protected volatile int zzhl = -1;

    public static final <T extends zzt> T zza(T t16, byte[] bArr, int i16, int i17) throws zzs {
        try {
            zzk zzkVarZza = zzk.zza(bArr, 0, i17);
            t16.zza(zzkVarZza);
            zzkVarZza.zzc(0);
            return t16;
        } catch (zzs e16) {
            throw e16;
        } catch (IOException e17) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e17);
        }
    }

    public static final byte[] zzb(zzt zztVar) {
        int iZzx = zztVar.zzx();
        byte[] bArr = new byte[iZzx];
        try {
            zzl zzlVarZzb = zzl.zzb(bArr, 0, iZzx);
            zztVar.zza(zzlVarZzb);
            zzlVarZzb.zzr();
            return bArr;
        } catch (IOException e16) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e16);
        }
    }

    public String toString() {
        return zzu.zzc(this);
    }

    public abstract zzt zza(zzk zzkVar);

    public int zzg() {
        return 0;
    }

    @Override // 
    /* renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zzt clone() {
        return (zzt) super.clone();
    }

    public final int zzx() {
        int iZzg = zzg();
        this.zzhl = iZzg;
        return iZzg;
    }

    public void zza(zzl zzlVar) {
    }
}
