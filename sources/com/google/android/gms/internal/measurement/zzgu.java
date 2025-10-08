package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final class zzgu implements Callable<List<zzjz>> {
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ String zzanh;
    private final /* synthetic */ String zzani;
    private final /* synthetic */ String zzanj;

    public zzgu(zzgn zzgnVar, String str, String str2, String str3) {
        this.zzanf = zzgnVar;
        this.zzanj = str;
        this.zzanh = str2;
        this.zzani = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzjz> call() {
        this.zzanf.zzajp.zzkx();
        return this.zzanf.zzajp.zzix().zzb(this.zzanj, this.zzanh, this.zzani);
    }
}
