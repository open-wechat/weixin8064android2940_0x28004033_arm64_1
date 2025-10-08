package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzfn implements Runnable {
    private final String packageName;
    private final int status;
    private final zzfm zzajh;
    private final Throwable zzaji;
    private final byte[] zzajj;
    private final Map<String, List<String>> zzajk;

    private zzfn(String str, zzfm zzfmVar, int i16, Throwable th6, byte[] bArr, Map<String, List<String>> map) {
        Preconditions.checkNotNull(zzfmVar);
        this.zzajh = zzfmVar;
        this.status = i16;
        this.zzaji = th6;
        this.zzajj = bArr;
        this.packageName = str;
        this.zzajk = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzajh.zza(this.packageName, this.status, this.zzaji, this.zzajj, this.zzajk);
    }
}
