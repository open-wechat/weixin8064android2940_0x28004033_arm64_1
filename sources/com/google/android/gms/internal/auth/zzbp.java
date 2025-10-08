package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* loaded from: classes11.dex */
final class zzbp extends zzbg {
    private final /* synthetic */ zzbo zzed;

    public zzbp(zzbo zzboVar) {
        this.zzed = zzboVar;
    }

    @Override // com.google.android.gms.internal.auth.zzbg, com.google.android.gms.internal.auth.zzbi
    public final void zzd(ProxyResponse proxyResponse) {
        this.zzed.setResult((zzbo) new zzbq(proxyResponse));
    }
}
