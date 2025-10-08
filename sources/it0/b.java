package it0;

import ah0.v;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.o;
import na0.z;
import nt0.kc;
import rg0.j1;
import xu4.a0;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f272371a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final jt0.b f272372b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f272373c;

    /* renamed from: d, reason: collision with root package name */
    public static final ReentrantReadWriteLock f272374d;

    static {
        z zVar = (z) n0.c(z.class);
        zVar.getClass();
        j1.b().c();
        jt0.b bVar = zVar.f309524m;
        if (bVar == null) {
            zVar.requireAccountInitialized();
            zVar.da();
            a0 a0Var = zVar.f309522h;
            o.d(a0Var);
            bVar = new jt0.b(a0Var);
        }
        zVar.f309524m = bVar;
        f272372b = bVar;
        f272373c = new ConcurrentHashMap(100);
        f272374d = new ReentrantReadWriteLock();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final jt0.a a(java.lang.String r11, boolean r12) {
        /*
            r10 = this;
            java.lang.String r0 = "mediaId"
            kotlin.jvm.internal.o.g(r11, r0)
            int r0 = r11.length()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto Lf
            r0 = r1
            goto L10
        Lf:
            r0 = r2
        L10:
            if (r0 == 0) goto L1a
            jt0.a r12 = new jt0.a
            r12.<init>()
            r12.field_mediaId = r11
            return r12
        L1a:
            java.util.concurrent.ConcurrentHashMap r0 = it0.b.f272373c
            java.lang.Object r3 = r0.get(r11)
            jt0.a r3 = (jt0.a) r3
            java.lang.String r4 = ", memoryCache size:"
            r5 = 0
            java.lang.String r6 = "[query] mediaId="
            java.lang.String r7 = "Finder.MediaCacheLogic"
            if (r3 == 0) goto L54
            java.lang.Object r3 = r0.get(r11)
            jt0.a r3 = (jt0.a) r3
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r6)
            r8.append(r11)
            java.lang.String r9 = " hit memory cache:"
            r8.append(r9)
            r8.append(r3)
            r8.append(r4)
            int r9 = r0.size()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r5)
            if (r3 != 0) goto L8b
        L54:
            java.util.concurrent.locks.ReentrantReadWriteLock r3 = it0.b.f272374d
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r3.readLock()
            r3.lock()
            jt0.b r8 = it0.b.f272372b     // Catch: java.lang.Throwable -> Le9
            jt0.a r8 = r8.x0(r11)     // Catch: java.lang.Throwable -> Le9
            r3.unlock()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r11)
            java.lang.String r9 = " hit db cache:"
            r3.append(r9)
            r3.append(r8)
            r3.append(r4)
            int r4 = r0.size()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r5)
            r0.put(r11, r8)
            r3 = r8
        L8b:
            if (r12 == 0) goto Le8
            java.lang.String r12 = r3.y0()
            int r12 = r12.length()
            if (r12 <= 0) goto L98
            goto L99
        L98:
            r1 = r2
        L99:
            if (r1 == 0) goto Le8
            java.lang.String r12 = r3.y0()
            boolean r12 = com.tencent.mm.vfs.w6.k(r12)
            if (r12 != 0) goto Le8
            r0 = 0
            r3.field_cacheSize = r0
            r3.field_totalSize = r0
            r3.field_hasPlayed = r2
            java.lang.String r12 = ""
            r3.field_specFormat = r12
            r3.field_codecFormat = r2
            r3.field_moovReady = r2
            r3.field_audioBitrate = r2
            r3.field_videoBitrate = r2
            r3.field_frameRate = r2
            r3.field_netProfile = r12
            r12 = -2
            r3.field_state = r12
            java.lang.String r12 = "query"
            r10.b(r3, r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r6)
            r12.append(r11)
            java.lang.String r11 = " not found file. cache:"
            r12.append(r11)
            r12.append(r3)
            java.lang.String r11 = " filePath="
            r12.append(r11)
            java.lang.String r11 = r3.y0()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r11, r5)
        Le8:
            return r3
        Le9:
            r11 = move-exception
            r3.unlock()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: it0.b.a(java.lang.String, boolean):jt0.a");
    }

    public final void b(jt0.a cache, String invokeSource) {
        o.g(cache, "cache");
        o.g(invokeSource, "invokeSource");
        cache.field_updateTime = kc.c();
        ConcurrentHashMap concurrentHashMap = f272373c;
        String field_mediaId = cache.field_mediaId;
        o.f(field_mediaId, "field_mediaId");
        concurrentHashMap.put(field_mediaId, cache);
        String field_mediaId2 = cache.field_mediaId;
        o.f(field_mediaId2, "field_mediaId");
        v.M("FinderMediaCacheUpdateThread", false, new a(cache, field_mediaId2));
        StringBuilder sb6 = new StringBuilder("replaced ");
        sb6.append(invokeSource);
        sb6.append(" isExist=");
        String field_mediaId3 = cache.field_mediaId;
        o.f(field_mediaId3, "field_mediaId");
        ReentrantReadWriteLock.ReadLock lock = f272374d.readLock();
        lock.lock();
        try {
            boolean zO0 = f272372b.O0(field_mediaId3);
            lock.unlock();
            sb6.append(zO0);
            sb6.append(' ');
            sb6.append(cache);
            sb6.append(' ');
            m2.j("Finder.MediaCacheLogic", sb6.toString(), null);
        } catch (Throwable th6) {
            lock.unlock();
            throw th6;
        }
    }

    public final void c(String mediaId, String originalMediaId, String url, int i16, String specFormat, int i17, long j16, long j17, int i18, int i19, String str, String str2) {
        o.g(mediaId, "mediaId");
        o.g(originalMediaId, "originalMediaId");
        o.g(url, "url");
        o.g(specFormat, "specFormat");
        jt0.a aVarA = a(mediaId, false);
        aVarA.field_mediaId = mediaId;
        aVarA.field_originMediaId = originalMediaId;
        aVarA.field_url = url;
        aVarA.field_specFormat = specFormat;
        aVarA.field_codecFormat = i16;
        aVarA.field_dynamicRangeType = i17;
        aVarA.field_cacheSize = j16;
        aVarA.field_totalSize = j17;
        aVarA.field_state = i18;
        aVarA.field_duration = i19;
        aVarA.field_urlToken = str;
        aVarA.field_decodeKey = str2;
        b(aVarA, "store");
        m2.j("Finder.MediaCacheLogic", "store mediaId:" + mediaId + " cache:" + aVarA, null);
    }
}
