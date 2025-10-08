package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
final class zzxf {
    private final ConcurrentHashMap<zzxg, List<Throwable>> zzboa = new ConcurrentHashMap<>(16, 0.75f, 10);
    private final ReferenceQueue<Throwable> zzbob = new ReferenceQueue<>();

    public final List<Throwable> zza(Throwable th6, boolean z16) {
        while (true) {
            Reference<? extends Throwable> referencePoll = this.zzbob.poll();
            if (referencePoll == null) {
                return this.zzboa.get(new zzxg(th6, null));
            }
            this.zzboa.remove(referencePoll);
        }
    }
}
