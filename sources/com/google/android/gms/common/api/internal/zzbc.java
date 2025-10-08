package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* loaded from: classes11.dex */
public interface zzbc {
    void begin();

    void connect();

    boolean disconnect();

    <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T t16);

    <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T t16);

    void onConnected(Bundle bundle);

    void onConnectionSuspended(int i16);

    void zza(ConnectionResult connectionResult, Api<?> api, boolean z16);
}
