package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzaby;

/* loaded from: classes14.dex */
public abstract class zzaby<M extends zzaby<M>> extends zzace {
    protected zzaca zzbww;

    @Override // com.google.android.gms.internal.measurement.zzace
    public /* synthetic */ Object clone() {
        zzaby zzabyVar = (zzaby) super.clone();
        zzacc.zza(this, zzabyVar);
        return zzabyVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public int zza() {
        if (this.zzbww == null) {
            return 0;
        }
        int iZza = 0;
        for (int i16 = 0; i16 < this.zzbww.size(); i16++) {
            iZza += this.zzbww.zzau(i16).zza();
        }
        return iZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    /* renamed from: zzvf */
    public final /* synthetic */ zzace clone() {
        return (zzaby) clone();
    }

    public final <T> T zza(zzabz<M, T> zzabzVar) {
        zzacb zzacbVarZzat;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar == null || (zzacbVarZzat = zzacaVar.zzat(zzabzVar.tag >>> 3)) == null) {
            return null;
        }
        return (T) zzacbVarZzat.zzb(zzabzVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (this.zzbww == null) {
            return;
        }
        for (int i16 = 0; i16 < this.zzbww.size(); i16++) {
            this.zzbww.zzau(i16).zza(zzabwVar);
        }
    }

    public final boolean zza(zzabv zzabvVar, int i16) throws zzacd, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzacb zzacbVarZzat;
        int position = zzabvVar.getPosition();
        if (!zzabvVar.zzak(i16)) {
            return false;
        }
        int i17 = i16 >>> 3;
        zzacg zzacgVar = new zzacg(i16, zzabvVar.zzc(position, zzabvVar.getPosition() - position));
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar == null) {
            this.zzbww = new zzaca();
            zzacbVarZzat = null;
        } else {
            zzacbVarZzat = zzacaVar.zzat(i17);
        }
        if (zzacbVarZzat == null) {
            zzacbVarZzat = new zzacb();
            this.zzbww.zza(i17, zzacbVarZzat);
        }
        zzacbVarZzat.zza(zzacgVar);
        return true;
    }
}
