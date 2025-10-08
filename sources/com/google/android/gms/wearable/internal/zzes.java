package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzes<T> extends zzgm<Status> {
    private WeakReference<Map<T, zzhk<T>>> zzec;
    private WeakReference<T> zzed;

    public zzes(Map<T, zzhk<T>> map, T t16, BaseImplementation.ResultHolder<Status> resultHolder) {
        super(resultHolder);
        this.zzec = new WeakReference<>(map);
        this.zzed = new WeakReference<>(t16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzek
    public final void zza(Status status) {
        Map<T, zzhk<T>> map = this.zzec.get();
        T t16 = this.zzed.get();
        if (!status.getStatus().isSuccess() && map != null && t16 != null) {
            synchronized (map) {
                zzhk<T> zzhkVarRemove = map.remove(t16);
                if (zzhkVarRemove != null) {
                    zzhkVarRemove.clear();
                }
            }
        }
        zza((zzes<T>) status);
    }
}
