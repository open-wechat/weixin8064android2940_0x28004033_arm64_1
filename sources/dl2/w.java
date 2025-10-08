package dl2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.e40;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gl.q4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import lt4.i0;
import nt0.kc;
import sf2.d3;

/* loaded from: classes13.dex */
public final class w {

    /* renamed from: a */
    public static final w f214876a = new w();

    /* renamed from: b */
    public static final e40 f214877b = (e40) ((w6) n0.c(w6.class)).B.getValue();

    /* renamed from: c */
    public static final ConcurrentHashMap f214878c = new ConcurrentHashMap(100);

    /* renamed from: d */
    public static final ConcurrentHashMap f214879d = new ConcurrentHashMap(100);

    /* renamed from: e */
    public static final ReentrantReadWriteLock f214880e = new ReentrantReadWriteLock();

    public static void b(w wVar, long j16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = 604800000;
        }
        wVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        i0 i0Var = q4.G;
        i0Var.getClass();
        lt4.h0 h0VarX = q4.H.x(Long.valueOf(jCurrentTimeMillis));
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.c();
        lt4.e eVar = (lt4.e) h0VarX;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        kotlin.jvm.internal.o.g(table, "table");
        ht4.i0 i0Var2 = f214877b.f119571d;
        int iDelete = i0Var2 != null ? i0Var2.delete(table, strC, strArrE) : -1;
        m2.j("Finder.MediaCacheLogic", "[deleteExpired] before=" + jCurrentTimeMillis + " ret=" + iDelete + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static sf2.d3 c(dl2.w r8, java.lang.String r9, boolean r10, boolean r11, boolean r12, int r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.w.c(dl2.w, java.lang.String, boolean, boolean, boolean, int, java.lang.Object):sf2.d3");
    }

    public static void h(w wVar, long j16, String mediaId, String originalMediaId, String url, int i16, String specFormat, int i17, long j17, long j18, int i18, int i19, String str, String str2, boolean z16, boolean z17, int i26, Object obj) {
        boolean z18 = (i26 & 8192) != 0 ? false : z16;
        boolean z19 = (i26 & 16384) != 0 ? false : z17;
        wVar.getClass();
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(originalMediaId, "originalMediaId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(specFormat, "specFormat");
        d3 d3VarC = c(wVar, mediaId, false, false, false, 12, null);
        d3VarC.field_feedId = j16;
        d3VarC.field_mediaId = mediaId;
        d3VarC.field_originMediaId = originalMediaId;
        d3VarC.field_url = url;
        d3VarC.field_reqFormat = i16;
        d3VarC.field_fileFormat = specFormat;
        d3VarC.field_dynamicRangeType = i17;
        d3VarC.field_cacheSize = j17;
        d3VarC.field_totalSize = j18;
        d3VarC.field_state = i18;
        d3VarC.field_duration = i19;
        d3VarC.field_urlToken = str;
        d3VarC.field_decodeKey = str2;
        if (z18) {
            d3VarC.field_moovReady = true;
        }
        d3VarC.field_isHlsSpec = z19;
        wVar.g(d3VarC, "store");
        m2.j("Finder.MediaCacheLogic", "store feedId:" + ah0.v.t(j16) + " mediaId:" + mediaId + " cache:" + d3VarC, null);
    }

    /* JADX WARN: Finally extract failed */
    public final boolean a() {
        ReentrantReadWriteLock reentrantReadWriteLock = f214880e;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i16 = 0; i16 < readHoldCount; i16++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            e40 e40Var = f214877b;
            int iDelete = e40Var.f119571d.delete(e40Var.getTableName(), "rowid >= ?", new String[]{"0"});
            for (int i17 = 0; i17 < readHoldCount; i17++) {
                lock.lock();
            }
            writeLock.unlock();
            m2.j("Finder.MediaCacheLogic", "[deleteAll] ret=" + iDelete, null);
            f214878c.clear();
            return iDelete >= 0;
        } catch (Throwable th6) {
            for (int i18 = 0; i18 < readHoldCount; i18++) {
                lock.lock();
            }
            writeLock.unlock();
            throw th6;
        }
    }

    public final List d(String originalMediaId) {
        kotlin.jvm.internal.o.g(originalMediaId, "originalMediaId");
        ReentrantReadWriteLock.ReadLock lock = f214880e.readLock();
        lock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = f214879d;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(originalMediaId);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(f214877b.O0(originalMediaId));
                concurrentHashMap.put(originalMediaId, copyOnWriteArrayList);
            }
            return copyOnWriteArrayList;
        } finally {
            lock.unlock();
        }
    }

    public final float e(String mediaId, String originalMediaId, long j16) {
        float f16;
        int i16;
        float f17;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(originalMediaId, "originalMediaId");
        if (TextUtils.isEmpty(mediaId)) {
            Object next = null;
            if (!TextUtils.isEmpty(originalMediaId)) {
                Iterator it = d(originalMediaId).iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j17 = ((d3) next).field_updateTime;
                        do {
                            Object next2 = it.next();
                            long j18 = ((d3) next2).field_updateTime;
                            if (j17 < j18) {
                                next = next2;
                                j17 = j18;
                            }
                        } while (it.hasNext());
                    }
                }
                d3 d3Var = (d3) next;
                if (d3Var != null) {
                    f16 = d3Var.field_playProgress;
                    i16 = d3Var.field_duration;
                    f17 = i16;
                }
                return 0.0f;
            }
            if (j16 != 0) {
                ReentrantReadWriteLock.ReadLock lock = f214880e.readLock();
                lock.lock();
                try {
                    LinkedList linkedListX0 = f214877b.x0(j16);
                    lock.unlock();
                    Iterator it5 = linkedListX0.iterator();
                    if (it5.hasNext()) {
                        next = it5.next();
                        if (it5.hasNext()) {
                            long j19 = ((d3) next).field_updateTime;
                            do {
                                Object next3 = it5.next();
                                long j26 = ((d3) next3).field_updateTime;
                                if (j19 < j26) {
                                    next = next3;
                                    j19 = j26;
                                }
                            } while (it5.hasNext());
                        }
                    }
                    d3 d3Var2 = (d3) next;
                    if (d3Var2 != null) {
                        f16 = d3Var2.field_playProgress;
                        i16 = d3Var2.field_duration;
                        f17 = i16;
                    }
                } catch (Throwable th6) {
                    lock.unlock();
                    throw th6;
                }
            }
            return 0.0f;
        }
        d3 d3VarC = c(this, mediaId, false, false, false, 14, null);
        f17 = d3VarC.field_playProgress;
        f16 = d3VarC.field_duration;
        return f17 * f16;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l f(long r7) {
        /*
            r6 = this;
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto L5b
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = dl2.w.f214880e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            com.tencent.mm.plugin.finder.storage.e40 r1 = dl2.w.f214877b     // Catch: java.lang.Throwable -> L56
            java.util.LinkedList r7 = r1.x0(r7)     // Catch: java.lang.Throwable -> L56
            r0.unlock()
            java.util.Iterator r7 = r7.iterator()
            boolean r8 = r7.hasNext()
            if (r8 != 0) goto L24
            r7 = 0
            goto L4b
        L24:
            java.lang.Object r8 = r7.next()
            boolean r0 = r7.hasNext()
            if (r0 != 0) goto L30
        L2e:
            r7 = r8
            goto L4b
        L30:
            r0 = r8
            sf2.d3 r0 = (sf2.d3) r0
            long r0 = r0.field_updateTime
        L35:
            java.lang.Object r2 = r7.next()
            r3 = r2
            sf2.d3 r3 = (sf2.d3) r3
            long r3 = r3.field_updateTime
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 <= 0) goto L44
            r8 = r2
            r0 = r3
        L44:
            boolean r2 = r7.hasNext()
            if (r2 != 0) goto L35
            goto L2e
        L4b:
            sf2.d3 r7 = (sf2.d3) r7
            if (r7 == 0) goto L5b
            float r8 = r7.field_playProgress
            int r7 = r7.field_duration
            float r0 = (float) r7
            float r8 = r8 * r0
            goto L5d
        L56:
            r7 = move-exception
            r0.unlock()
            throw r7
        L5b:
            r8 = 0
            r7 = 0
        L5d:
            oh5.l r0 = new oh5.l
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r0.<init>(r8, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.w.f(long):oh5.l");
    }

    public final void g(d3 cache, String invokeSource) {
        kotlin.jvm.internal.o.g(cache, "cache");
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        cache.field_updateTime = kc.c();
        ConcurrentHashMap concurrentHashMap = f214878c;
        String field_mediaId = cache.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        concurrentHashMap.put(field_mediaId, cache);
        String field_mediaId2 = cache.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId2, "field_mediaId");
        i(field_mediaId2, cache, true);
        m2.j("Finder.MediaCacheLogic", "replaced " + invokeSource + ' ' + cache + ' ', null);
    }

    public final void i(String str, d3 d3Var, boolean z16) {
        ah0.v.M("FinderMediaCacheUpdateThread", false, new v(d3Var, z16, str));
    }

    public final void j(String mediaId, Integer num, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        d3 d3VarC = c(this, mediaId, false, false, false, 14, null);
        if (num != null) {
            d3VarC.field_reqFormat = num.intValue();
        }
        if (str != null) {
            d3VarC.field_fileFormat = str;
        }
        i(mediaId, d3VarC, false);
    }

    public final d3 k(String mediaId, String fileFormat) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        d3 d3VarC = c(this, mediaId, false, false, false, 14, null);
        d3VarC.field_moovReady = true;
        if (!kotlin.jvm.internal.o.b(d3VarC.field_fileFormat, fileFormat)) {
            d3VarC.field_fileFormat = fileFormat;
        }
        i(mediaId, d3VarC, false);
        return d3VarC;
    }

    public final void l(String mediaId, String profile) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(profile, "profile");
        if (profile.length() == 0) {
            return;
        }
        try {
            d3 d3VarC = c(this, mediaId, false, false, false, 14, null);
            m2.j("Finder.MediaCacheLogic", "[netprofile] update " + mediaId + " with " + profile, null);
            d3VarC.field_netProfile = profile;
            f214877b.d1(d3VarC);
        } catch (Exception e16) {
            m2.e("Finder.MediaCacheLogic", "[netprofile] update " + mediaId + " failed " + e16.getLocalizedMessage(), null);
        }
    }

    public final void m(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        d3 d3VarC = c(this, mediaId, false, false, false, 14, null);
        Long lValueOf = Long.valueOf(j17);
        if (!Boolean.valueOf(lValueOf.longValue() > 0).booleanValue()) {
            lValueOf = null;
        }
        d3VarC.field_playProgress = lValueOf != null ? Float.valueOf((j16 * 1.0f) / lValueOf.longValue()).floatValue() : 0.0f;
        i(mediaId, d3VarC, false);
    }

    public final d3 n(String mediaId, long j16, long j17, int i16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        d3 d3VarC = c(this, mediaId, false, false, false, 14, null);
        d3VarC.field_cacheSize = j16;
        d3VarC.field_totalSize = j17;
        d3VarC.field_state = i16;
        i(mediaId, d3VarC, false);
        return d3VarC;
    }
}
