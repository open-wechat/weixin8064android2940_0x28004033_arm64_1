package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* loaded from: classes14.dex */
public abstract class zzace {
    protected volatile int zzbxh = -1;

    private static final <T extends zzace> T zzb(T t16, byte[] bArr, int i16, int i17) throws zzacd {
        try {
            zzabv zzabvVarZza = zzabv.zza(bArr, 0, i17);
            t16.zzb(zzabvVarZza);
            zzabvVarZza.zzaj(0);
            return t16;
        } catch (zzacd e16) {
            throw e16;
        } catch (IOException e17) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e17);
        }
    }

    public String toString() {
        return zzacf.zzc(this);
    }

    public int zza() {
        return 0;
    }

    public abstract zzace zzb(zzabv zzabvVar);

    @Override // 
    /* renamed from: zzvf, reason: merged with bridge method [inline-methods] */
    public zzace clone() {
        return (zzace) super.clone();
    }

    public final int zzvl() {
        if (this.zzbxh < 0) {
            zzvm();
        }
        return this.zzbxh;
    }

    public final int zzvm() {
        int iZza = zza();
        this.zzbxh = iZza;
        return iZza;
    }

    public static final <T extends zzace> T zza(T t16, byte[] bArr) {
        return (T) zzb(t16, bArr, 0, bArr.length);
    }

    public void zza(zzabw zzabwVar) {
    }

    public static final void zza(zzace zzaceVar, byte[] bArr, int i16, int i17) {
        try {
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, i17);
            zzaceVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
        } catch (IOException e16) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e16);
        }
    }
}
