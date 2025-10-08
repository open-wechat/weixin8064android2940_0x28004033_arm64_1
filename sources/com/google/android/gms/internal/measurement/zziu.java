package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zziu implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzjx zzanl;
    private final /* synthetic */ zzii zzape;
    private final /* synthetic */ boolean zzaph;

    public zziu(zzii zziiVar, boolean z16, zzjx zzjxVar, zzdz zzdzVar) {
        this.zzape = zziiVar;
        this.zzaph = z16;
        this.zzanl = zzjxVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzey zzeyVar = this.zzape.zzaoy;
        if (zzeyVar == null) {
            this.zzape.zzge().zzim().log("Discarding data. Failed to set user attribute");
        } else {
            this.zzape.zza(zzeyVar, this.zzaph ? null : this.zzanl, this.zzane);
            this.zzape.zzcu();
        }
    }
}
