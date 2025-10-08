package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final class zzgt implements Callable<List<zzjz>> {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ String zzanh;
    private final /* synthetic */ String zzani;

    public zzgt(zzgn zzgnVar, zzdz zzdzVar, String str, String str2) {
        this.zzanf = zzgnVar;
        this.zzane = zzdzVar;
        this.zzanh = str;
        this.zzani = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzjz> call() {
        this.zzanf.zzajp.zzkx();
        return this.zzanf.zzajp.zzix().zzb(this.zzane.packageName, this.zzanh, this.zzani);
    }
}
