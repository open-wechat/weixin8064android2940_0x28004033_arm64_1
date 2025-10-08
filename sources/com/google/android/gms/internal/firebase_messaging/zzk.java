package com.google.android.gms.internal.firebase_messaging;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
final class zzk extends WeakReference<Throwable> {
    private final int zzj;

    public zzk(Throwable th6, ReferenceQueue<Throwable> referenceQueue) {
        super(th6, referenceQueue);
        if (th6 == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.zzj = System.identityHashCode(th6);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzk.class) {
            if (this == obj) {
                return true;
            }
            zzk zzkVar = (zzk) obj;
            if (this.zzj == zzkVar.zzj && get() == zzkVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzj;
    }
}
