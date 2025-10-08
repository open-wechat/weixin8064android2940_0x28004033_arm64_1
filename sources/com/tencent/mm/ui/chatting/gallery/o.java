package com.tencent.mm.ui.chatting.gallery;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f189202a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f189203b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ReentrantReadWriteLock f189204c = new ReentrantReadWriteLock();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f189205d = new HashMap();

    public final boolean a(long j16) {
        Boolean bool = (Boolean) f189205d.get(Long.valueOf(j16));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void b() {
        f189204c.writeLock().lock();
        try {
            StringBuilder sb6 = new StringBuilder("pauseAll: pausing all downloaders, size=");
            ConcurrentHashMap concurrentHashMap = f189203b;
            sb6.append(concurrentHashMap.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.C2CThumbVideoDownloader", sb6.toString(), null);
            Set setKeySet = concurrentHashMap.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                t64.k kVar = (t64.k) f189203b.get(Long.valueOf(jLongValue));
                if (kVar != null) {
                    if (kVar.f361784f) {
                        c(jLongValue);
                    } else if (kVar.i()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.C2CThumbVideoDownloader", "pauseAll: pausing downloader[" + jLongValue + ']', null);
                        kVar.l();
                    }
                }
            }
        } finally {
            f189204c.writeLock().unlock();
        }
    }

    public final t64.k c(long j16) {
        return (t64.k) f189203b.remove(Long.valueOf(j16));
    }
}
