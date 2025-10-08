package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
final class zzaap<T> implements zzaav<T> {
    private final zzaal zzbtk;
    private final zzabj<?, ?> zzbtl;
    private final boolean zzbtm;
    private final zzzj<?> zzbtn;

    private zzaap(zzabj<?, ?> zzabjVar, zzzj<?> zzzjVar, zzaal zzaalVar) {
        this.zzbtl = zzabjVar;
        this.zzbtm = zzzjVar.zza(zzaalVar);
        this.zzbtn = zzzjVar;
        this.zzbtk = zzaalVar;
    }

    public static <T> zzaap<T> zza(zzabj<?, ?> zzabjVar, zzzj<?> zzzjVar, zzaal zzaalVar) {
        return new zzaap<>(zzabjVar, zzzjVar, zzaalVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzaav
    public final boolean equals(T t16, T t17) {
        if (!this.zzbtl.zzu(t16).equals(this.zzbtl.zzu(t17))) {
            return false;
        }
        if (this.zzbtm) {
            return this.zzbtn.zzs(t16).equals(this.zzbtn.zzs(t17));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzaav
    public final int hashCode(T t16) {
        int iHashCode = this.zzbtl.zzu(t16).hashCode();
        return this.zzbtm ? (iHashCode * 53) + this.zzbtn.zzs(t16).hashCode() : iHashCode;
    }
}
