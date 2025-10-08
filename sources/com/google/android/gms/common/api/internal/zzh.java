package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes11.dex */
public final class zzh<O extends Api.ApiOptions> {
    private final Api<O> mApi;
    private final O zzcl;
    private final boolean zzeb;
    private final int zzec;

    private zzh(Api<O> api) {
        this.zzeb = true;
        this.mApi = api;
        this.zzcl = null;
        this.zzec = System.identityHashCode(this);
    }

    public static <O extends Api.ApiOptions> zzh<O> zza(Api<O> api) {
        return new zzh<>(api);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return !this.zzeb && !zzhVar.zzeb && Objects.equal(this.mApi, zzhVar.mApi) && Objects.equal(this.zzcl, zzhVar.zzcl);
    }

    public final int hashCode() {
        return this.zzec;
    }

    public final String zzq() {
        return this.mApi.getName();
    }

    private zzh(Api<O> api, O o16) {
        this.zzeb = false;
        this.mApi = api;
        this.zzcl = o16;
        this.zzec = Objects.hashCode(api, o16);
    }

    public static <O extends Api.ApiOptions> zzh<O> zza(Api<O> api, O o16) {
        return new zzh<>(api, o16);
    }
}
