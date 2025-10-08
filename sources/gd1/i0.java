package gd1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import rd5.t0;

/* loaded from: classes14.dex */
public final class i0 extends AbsTPAssetResourceLoader {

    /* renamed from: q, reason: collision with root package name */
    public static final AtomicInteger f237553q = new AtomicInteger(1);

    /* renamed from: d, reason: collision with root package name */
    public final String f237554d;

    /* renamed from: e, reason: collision with root package name */
    public final String f237555e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f237556f;

    /* renamed from: g, reason: collision with root package name */
    public final String f237557g;

    /* renamed from: h, reason: collision with root package name */
    public final u f237558h;

    /* renamed from: i, reason: collision with root package name */
    public final String f237559i;

    /* renamed from: m, reason: collision with root package name */
    public final String f237560m;

    /* renamed from: n, reason: collision with root package name */
    public volatile Boolean f237561n;

    /* renamed from: o, reason: collision with root package name */
    public final di5.l f237562o;

    /* renamed from: p, reason: collision with root package name */
    public final di5.p f237563p;

    public i0(String srcUrl, String str, di5.p pVar, di5.l lVar) throws NoSuchAlgorithmException {
        x1 x1VarM;
        x1 x1VarM2;
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        this.f237554d = srcUrl;
        this.f237555e = str;
        this.f237556f = pVar;
        String str2 = "MicroMsg.AppBrand.ThumbCdnResourceLoader#" + hashCode();
        this.f237557g = str2;
        u uVarB = y.f237591a.b(srcUrl);
        this.f237558h = uVarB;
        t tVar = uVarB.f237587a;
        String downloadId = tVar.f237584b;
        this.f237559i = downloadId;
        String str3 = tVar.f237585c;
        this.f237560m = str3;
        h0 h0Var = new h0(this);
        this.f237562o = h0Var;
        g0 g0Var = new g0(this);
        this.f237563p = g0Var;
        m2.j(str2, "<init>, srcUrl: " + srcUrl + ", downloadId: " + downloadId + ", cachePath: " + str3, null);
        long j16 = 0;
        if (uVarB.f237587a.f237586d) {
            m2.j(str2, "<init>, already cached, startRet: true", null);
            this.f237561n = Boolean.TRUE;
            z7 z7VarA = z7.a(str3);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            long j17 = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L;
            m2.j(str2, "<init>, already cached, total: " + j17, null);
            if (pVar != null) {
                pVar.invoke(Long.valueOf(j17), Long.valueOf(j17));
            }
        } else {
            a0 a0Var = a0.f237517d;
            kotlin.jvm.internal.o.g(downloadId, "downloadId");
            m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "listenDownload, downloadId: ".concat(downloadId), null);
            ReentrantLock reentrantLock = a0.f237524n;
            reentrantLock.lock();
            try {
                HashMap map = a0.f237525o;
                Object hashSet = map.get(downloadId);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(downloadId, hashSet);
                }
                ((HashSet) hashSet).add(new WeakReference(g0Var));
                reentrantLock.unlock();
                ReentrantLock reentrantLock2 = a0.f237521h;
                reentrantLock2.lock();
                try {
                    Boolean bool = (Boolean) a0.f237522i.get(downloadId);
                    if (bool == null) {
                        HashMap map2 = a0.f237523m;
                        Object hashSet2 = map2.get(downloadId);
                        if (hashSet2 == null) {
                            hashSet2 = new HashSet();
                            map2.put(downloadId, hashSet2);
                        }
                        ((HashSet) hashSet2).add(new WeakReference(h0Var));
                    } else {
                        reentrantLock2.unlock();
                        h0Var.invoke(Boolean.valueOf(bool.booleanValue()));
                    }
                    f0 f0Var = f0.f237546d;
                    m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "onCacheStart, cacheInfo: " + uVarB.f237587a, null);
                    ((t0) t0.f344539d).h(new x(f0Var), "MicroMsg.AppBrand.ThumbCdnCacheManager");
                } finally {
                    reentrantLock2.unlock();
                }
            } catch (Throwable th6) {
                reentrantLock.unlock();
                throw th6;
            }
        }
        if (lVar != null) {
            z7 z7VarA2 = z7.a(str3);
            String str5 = z7VarA2.f199965f;
            if (str5 != null) {
                String strK2 = e8.k(str5, false, false);
                if (!z7VarA2.f199965f.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
            if (z2VarO2.a() && (x1VarM2 = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) {
                j16 = x1VarM2.f199919c;
            }
            lVar.invoke(Long.valueOf(j16));
        }
    }

    public final void a() {
        Object next;
        String str = this.f237557g;
        Object obj = null;
        m2.j(str, "onRelease", null);
        if (this.f237558h.f237587a.f237586d) {
            m2.j(str, "onRelease, already cached", null);
            return;
        }
        c();
        a0 a0Var = a0.f237517d;
        di5.l startCallback = this.f237562o;
        di5.p progressCallback = this.f237563p;
        String downloadId = this.f237559i;
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        kotlin.jvm.internal.o.g(startCallback, "startCallback");
        kotlin.jvm.internal.o.g(progressCallback, "progressCallback");
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "unListenDownload, downloadId: ".concat(downloadId), null);
        ReentrantLock reentrantLock = a0.f237521h;
        reentrantLock.lock();
        HashMap map = a0.f237523m;
        try {
            HashSet hashSet = (HashSet) map.get(downloadId);
            if (hashSet != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : hashSet) {
                    if (((WeakReference) obj2).get() == null) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    hashSet.remove((WeakReference) it.next());
                }
                Iterator it5 = hashSet.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next = it5.next();
                        if (kotlin.jvm.internal.o.b(startCallback, ((WeakReference) next).get())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                WeakReference weakReference = (WeakReference) next;
                if (weakReference != null) {
                    hashSet.remove(weakReference);
                }
                if (hashSet.isEmpty()) {
                    map.remove(downloadId);
                }
            }
            reentrantLock.unlock();
            ReentrantLock reentrantLock2 = a0.f237524n;
            reentrantLock2.lock();
            HashMap map2 = a0.f237525o;
            try {
                HashSet hashSet2 = (HashSet) map2.get(downloadId);
                if (hashSet2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : hashSet2) {
                        if (((WeakReference) obj3).get() == null) {
                            arrayList2.add(obj3);
                        }
                    }
                    Iterator it6 = arrayList2.iterator();
                    while (it6.hasNext()) {
                        hashSet2.remove((WeakReference) it6.next());
                    }
                    Iterator it7 = hashSet2.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            break;
                        }
                        Object next2 = it7.next();
                        if (kotlin.jvm.internal.o.b(progressCallback, ((WeakReference) next2).get())) {
                            obj = next2;
                            break;
                        }
                    }
                    WeakReference weakReference2 = (WeakReference) obj;
                    if (weakReference2 != null) {
                        hashSet2.remove(weakReference2);
                    }
                    if (hashSet2.isEmpty()) {
                        map2.remove(downloadId);
                    }
                }
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    public final void b() {
        boolean z16 = this.f237558h.f237587a.f237586d;
        String str = this.f237557g;
        if (z16) {
            m2.j(str, "startDownload, already cached", null);
        } else {
            m2.j(str, "startDownload", null);
            a0.f237517d.a(this, this.f237554d, this.f237555e, this.f237559i, this.f237560m, 0L, -1L);
        }
    }

    public final void c() {
        boolean z16 = this.f237558h.f237587a.f237586d;
        String str = this.f237557g;
        if (z16) {
            m2.j(str, "stopDownload, already cached", null);
            return;
        }
        m2.j(str, "stopDownload", null);
        try {
            a0.f237517d.b(this, this.f237559i);
        } catch (ConcurrentModificationException e16) {
            m2.n(str, e16, "stopDownload failure, ConcurrentModificationException", new Object[0]);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        return MimeTypes.VIDEO_MP4;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        return this.f237560m;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String fileName, String str) {
        x1 x1VarM;
        kotlin.jvm.internal.o.g(fileName, "fileName");
        long j16 = 0;
        if (!this.f237558h.f237587a.f237586d) {
            a0 a0Var = a0.f237517d;
            String downloadId = this.f237559i;
            kotlin.jvm.internal.o.g(downloadId, "downloadId");
            ReentrantLock reentrantLock = a0.f237518e;
            reentrantLock.lock();
            try {
                z zVar = (z) a0.f237519f.get(downloadId);
                if (zVar != null) {
                    j16 = zVar.f237594b;
                }
                return j16;
            } finally {
                reentrantLock.unlock();
            }
        }
        m2.j(this.f237557g, "getDataTotalSize, already cached", null);
        z7 z7VarA = z7.a(this.f237560m);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            return x1VarM.f199919c;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onReadData(int r22, java.lang.String r23, java.lang.String r24, long r25, long r27) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gd1.i0.onReadData(int, java.lang.String, java.lang.String, long, long):int");
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String fileName, String str, long j16, long j17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        b();
        Boolean bool = this.f237561n;
        if (!(bool != null ? bool.booleanValue() : false)) {
            m2.j(this.f237557g, "onStartReadData, start fail", null);
        }
        int andIncrement = f237553q.getAndIncrement();
        m2.j(this.f237557g, "onStartReadData, requestId: " + andIncrement, null);
        return andIncrement;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String fileName, String str, int i17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        return 0;
    }
}
