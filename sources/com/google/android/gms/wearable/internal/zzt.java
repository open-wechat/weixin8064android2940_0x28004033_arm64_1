package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.wearable.CapabilityApi;

/* loaded from: classes11.dex */
final class zzt implements zzc<CapabilityApi.CapabilityListener> {
    private final /* synthetic */ IntentFilter[] zzbr;

    public zzt(IntentFilter[] intentFilterArr) {
        this.zzbr = intentFilterArr;
    }

    @Override // com.google.android.gms.wearable.internal.zzc
    public final /* synthetic */ void zza(zzhg zzhgVar, BaseImplementation.ResultHolder resultHolder, CapabilityApi.CapabilityListener capabilityListener, ListenerHolder<CapabilityApi.CapabilityListener> listenerHolder) {
        zzhgVar.zza((BaseImplementation.ResultHolder<Status>) resultHolder, capabilityListener, listenerHolder, this.zzbr);
    }
}
