package com.google.android.gms.internal.stable;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
final class zzn extends WeakReference<Throwable> {
    private final int zzahl;

    public zzn(Throwable th6, ReferenceQueue<Throwable> referenceQueue) {
        super(th6, referenceQueue);
        if (th6 == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.zzahl = System.identityHashCode(th6);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzn.class) {
            if (this == obj) {
                return true;
            }
            zzn zznVar = (zzn) obj;
            if (this.zzahl == zznVar.zzahl && get() == zznVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzahl;
    }
}
