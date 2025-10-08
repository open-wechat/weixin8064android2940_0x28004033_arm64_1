package com.google.android.gms.iid;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes11.dex */
abstract class zzz<T> {
    final int what;
    final int zzck;
    final TaskCompletionSource<T> zzcl = new TaskCompletionSource<>();
    final Bundle zzcm;

    public zzz(int i16, int i17, Bundle bundle) {
        this.zzck = i16;
        this.what = i17;
        this.zzcm = bundle;
    }

    public String toString() {
        int i16 = this.what;
        int i17 = this.zzck;
        zzu();
        StringBuilder sb6 = new StringBuilder(55);
        sb6.append("Request { what=");
        sb6.append(i16);
        sb6.append(" id=");
        sb6.append(i17);
        sb6.append(" oneWay=false}");
        return sb6.toString();
    }

    public final void zzd(zzaa zzaaVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(this).length() + 14 + String.valueOf(zzaaVar).length());
        }
        this.zzcl.setException(zzaaVar);
    }

    public abstract void zzh(Bundle bundle);

    public abstract boolean zzu();
}
