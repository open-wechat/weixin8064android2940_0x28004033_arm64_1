package com.google.android.gms.internal.auth;

import android.content.Context;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes11.dex */
final class zzbo extends zzbm {
    private final /* synthetic */ ProxyRequest zzec;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbo(zzbn zzbnVar, GoogleApiClient googleApiClient, ProxyRequest proxyRequest) {
        super(googleApiClient);
        this.zzec = proxyRequest;
    }

    @Override // com.google.android.gms.internal.auth.zzbm
    public final void zzd(Context context, zzbk zzbkVar) {
        zzbkVar.zzd(new zzbp(this), this.zzec);
    }
}
