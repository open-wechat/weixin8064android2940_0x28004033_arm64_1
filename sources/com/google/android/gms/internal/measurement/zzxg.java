package com.google.android.gms.internal.measurement;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
final class zzxg extends WeakReference<Throwable> {
    private final int zzboc;

    public zzxg(Throwable th6, ReferenceQueue<Throwable> referenceQueue) {
        super(th6, null);
        if (th6 == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.zzboc = System.identityHashCode(th6);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzxg.class) {
            if (this == obj) {
                return true;
            }
            zzxg zzxgVar = (zzxg) obj;
            if (this.zzboc == zzxgVar.zzboc && get() == zzxgVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzboc;
    }
}
