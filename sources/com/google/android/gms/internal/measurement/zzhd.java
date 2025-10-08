package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final class zzhd implements Callable<List<zzjz>> {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;

    public zzhd(zzgn zzgnVar, zzdz zzdzVar) {
        this.zzanf = zzgnVar;
        this.zzane = zzdzVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzjz> call() {
        this.zzanf.zzajp.zzkx();
        return this.zzanf.zzajp.zzix().zzbb(this.zzane.packageName);
    }
}
