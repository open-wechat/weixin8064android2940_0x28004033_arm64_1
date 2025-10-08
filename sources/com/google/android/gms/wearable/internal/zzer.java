package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzer<T> {
    private final Map<T, zzhk<T>> zzeb = new HashMap();

    public final void zza(IBinder iBinder) {
        zzep zzeqVar;
        synchronized (this.zzeb) {
            if (iBinder == null) {
                zzeqVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
                zzeqVar = iInterfaceQueryLocalInterface instanceof zzep ? (zzep) iInterfaceQueryLocalInterface : new zzeq(iBinder);
            }
            zzgz zzgzVar = new zzgz();
            for (Map.Entry<T, zzhk<T>> entry : this.zzeb.entrySet()) {
                zzhk<T> value = entry.getValue();
                try {
                    zzeqVar.zza(zzgzVar, new zzd(value));
                    if (Log.isLoggable("WearableClient", 3)) {
                        new StringBuilder(String.valueOf(entry.getKey()).length() + 27 + String.valueOf(value).length());
                    }
                } catch (RemoteException unused) {
                    new StringBuilder(String.valueOf(entry.getKey()).length() + 32 + String.valueOf(value).length());
                }
            }
        }
    }

    public final void zza(zzhg zzhgVar, BaseImplementation.ResultHolder<Status> resultHolder, T t16) {
        synchronized (this.zzeb) {
            zzhk<T> zzhkVarRemove = this.zzeb.remove(t16);
            if (zzhkVarRemove == null) {
                if (Log.isLoggable("WearableClient", 2)) {
                    new StringBuilder(String.valueOf(t16).length() + 25);
                }
                resultHolder.setResult(new Status(4002));
            } else {
                zzhkVarRemove.clear();
                if (Log.isLoggable("WearableClient", 2)) {
                    new StringBuilder(String.valueOf(t16).length() + 24);
                }
                ((zzep) zzhgVar.getService()).zza(new zzet(this.zzeb, t16, resultHolder), new zzfw(zzhkVarRemove));
            }
        }
    }

    public final void zza(zzhg zzhgVar, BaseImplementation.ResultHolder<Status> resultHolder, T t16, zzhk<T> zzhkVar) {
        synchronized (this.zzeb) {
            if (this.zzeb.get(t16) != null) {
                if (Log.isLoggable("WearableClient", 2)) {
                    new StringBuilder(String.valueOf(t16).length() + 20);
                }
                resultHolder.setResult(new Status(4001));
                return;
            }
            if (Log.isLoggable("WearableClient", 2)) {
                new StringBuilder(String.valueOf(t16).length() + 14);
            }
            this.zzeb.put(t16, zzhkVar);
            try {
                ((zzep) zzhgVar.getService()).zza(new zzes(this.zzeb, t16, resultHolder), new zzd(zzhkVar));
            } catch (RemoteException e16) {
                if (Log.isLoggable("WearableClient", 3)) {
                    new StringBuilder(String.valueOf(t16).length() + 39);
                }
                this.zzeb.remove(t16);
                throw e16;
            }
        }
    }
}
