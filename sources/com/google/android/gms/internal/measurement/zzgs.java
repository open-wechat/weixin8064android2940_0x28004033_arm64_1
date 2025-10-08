package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzgs implements Runnable {
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ zzed zzang;

    public zzgs(zzgn zzgnVar, zzed zzedVar) {
        this.zzanf = zzgnVar;
        this.zzang = zzedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        zzjr zzjrVar = this.zzanf.zzajp;
        zzed zzedVar = this.zzang;
        zzdz zzdzVarZzcb = zzjrVar.zzcb(zzedVar.packageName);
        if (zzdzVarZzcb != null) {
            zzjrVar.zzb(zzedVar, zzdzVarZzcb);
        }
    }
}
