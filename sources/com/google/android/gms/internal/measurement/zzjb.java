package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
final class zzjb implements Runnable {
    private final /* synthetic */ zziw zzapn;

    public zzjb(zziw zziwVar) {
        this.zzapn = zziwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzii.zza(this.zzapn.zzape, (zzey) null);
        this.zzapn.zzape.zzkg();
    }
}
