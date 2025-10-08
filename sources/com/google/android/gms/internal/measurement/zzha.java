package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final class zzha implements Callable<byte[]> {
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ String zzanj;
    private final /* synthetic */ zzeu zzank;

    public zzha(zzgn zzgnVar, zzeu zzeuVar, String str) {
        this.zzanf = zzgnVar;
        this.zzank = zzeuVar;
        this.zzanj = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ byte[] call() {
        this.zzanf.zzajp.zzkx();
        return this.zzanf.zzajp.zza(this.zzank, this.zzanj);
    }
}
