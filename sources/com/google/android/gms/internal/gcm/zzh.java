package com.google.android.gms.internal.gcm;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
final class zzh {
    private final ConcurrentHashMap<zzi, List<Throwable>> zzdf = new ConcurrentHashMap<>(16, 0.75f, 10);
    private final ReferenceQueue<Throwable> zzdg = new ReferenceQueue<>();

    public final List<Throwable> zzd(Throwable th6, boolean z16) {
        while (true) {
            Reference<? extends Throwable> referencePoll = this.zzdg.poll();
            if (referencePoll == null) {
                break;
            }
            this.zzdf.remove(referencePoll);
        }
        List<Throwable> list = this.zzdf.get(new zzi(th6, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.zzdf.putIfAbsent(new zzi(th6, this.zzdg), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
