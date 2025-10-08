package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
final class zzjs implements zzfm {
    private final /* synthetic */ String zzaqt;
    private final /* synthetic */ zzjr zzaqu;

    public zzjs(zzjr zzjrVar, String str) {
        this.zzaqu = zzjrVar;
        this.zzaqt = str;
    }

    @Override // com.google.android.gms.internal.measurement.zzfm
    public final void zza(String str, int i16, Throwable th6, byte[] bArr, Map<String, List<String>> map) {
        this.zzaqu.zza(i16, th6, bArr, this.zzaqt);
    }
}
