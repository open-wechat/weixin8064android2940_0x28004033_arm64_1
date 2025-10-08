package gd1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import ph5.n0;

/* loaded from: classes14.dex */
public final class a0 implements dm.j, dm.m {

    /* renamed from: d */
    public static final a0 f237517d = new a0();

    /* renamed from: e */
    public static final ReentrantLock f237518e = new ReentrantLock();

    /* renamed from: f */
    public static final HashMap f237519f = new HashMap();

    /* renamed from: g */
    public static final HashMap f237520g = new HashMap();

    /* renamed from: h */
    public static final ReentrantLock f237521h = new ReentrantLock();

    /* renamed from: i */
    public static final HashMap f237522i = new HashMap();

    /* renamed from: m */
    public static final HashMap f237523m = new HashMap();

    /* renamed from: n */
    public static final ReentrantLock f237524n = new ReentrantLock();

    /* renamed from: o */
    public static final HashMap f237525o = new HashMap();

    /* renamed from: p */
    public static final ReentrantLock f237526p = new ReentrantLock();

    /* renamed from: q */
    public static di5.l f237527q;

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "getCdnAuthInfo, mediaId: " + str, null);
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "callback, mediaId: " + mediaId + ", startRet: " + i16, null);
        if (i16 == 0) {
            return 0;
        }
        ReentrantLock reentrantLock = f237521h;
        reentrantLock.lock();
        try {
            f237522i.put(mediaId, Boolean.FALSE);
            HashSet hashSet = (HashSet) f237523m.get(mediaId);
            if (hashSet == null) {
                return 0;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                }
            }
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(Object caller, String srcUrl, String str, String downloadId, String cachePath, long j16, long j17) {
        String str2;
        String str3;
        Object[] objArr;
        int iStartHttpVideoStreamingDownload;
        String str4;
        kotlin.jvm.internal.o.g(caller, "caller");
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        kotlin.jvm.internal.o.g(cachePath, "cachePath");
        ReentrantLock reentrantLock = f237518e;
        reentrantLock.lock();
        try {
            HashMap map = f237519f;
            z zVar = (z) map.get(downloadId);
            reentrantLock.unlock();
            if (zVar == null) {
                ReentrantLock reentrantLock2 = f237526p;
                reentrantLock2.lock();
                try {
                    di5.l lVar = f237527q;
                    if (lVar != null) {
                        lVar.invoke(downloadId);
                    }
                    z zVar2 = new z(srcUrl, downloadId, cachePath, 0L, 0L, 24, null);
                    str3 = "MicroMsg.AppBrand.ThumbCdnDownloadManager";
                    objArr = null;
                    m2.j(str3, "startDownload, addDownloadTask", null);
                    b bVar = b.f237528d;
                    dm.n nVar = new dm.n();
                    nVar.D1 = srcUrl;
                    nVar.field_mediaId = downloadId;
                    nVar.field_fullpath = cachePath;
                    nVar.E1 = str;
                    nVar.f214980y1 = 1;
                    a0 a0Var = f237517d;
                    nVar.f214949f = a0Var;
                    nVar.T1 = a0Var;
                    nVar.f214947d = "task_AppbrandCdnService_2";
                    nVar.W = 4;
                    str2 = "MicroMsg.AppBrandCdnService";
                    m2.j(str2, "addDownloadTask, mediaId: " + nVar.field_mediaId, null);
                    ConcurrentHashMap concurrentHashMap = b.f237530f;
                    if (concurrentHashMap.putIfAbsent(nVar.field_mediaId, nVar) == null) {
                        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
                        c2CDownloadRequest.fileKey = nVar.field_mediaId;
                        c2CDownloadRequest.url = nVar.D1;
                        c2CDownloadRequest.referer = nVar.E1;
                        c2CDownloadRequest.setSavePath(nVar.field_fullpath);
                        c2CDownloadRequest.fileType = CdnLogic.kMediaTypeAdVideo;
                        c2CDownloadRequest.concurrentCount = 10;
                        c2CDownloadRequest.preloadRatio = nVar.field_preloadRatio;
                        c2CDownloadRequest.preloadMinSize = nVar.f214971x;
                        if (x8.K0(nVar.E1) || ((Boolean) ((oh5.n) b.f237531g).getValue()).booleanValue()) {
                            str4 = "User-Agent:" + bVar.b() + "\r\nAccept-Encoding:identity\nContent-Type:\r\n";
                        } else {
                            str4 = "User-Agent:" + bVar.b() + "\r\nAccept-Encoding:identity\nContent-Type:\r\nReferer:" + nVar.E1 + APLogFileUtil.SEPARATOR_LINE;
                        }
                        c2CDownloadRequest.customHeader = str4;
                        iStartHttpVideoStreamingDownload = CdnLogic.startHttpVideoStreamingDownload(c2CDownloadRequest, bVar, bVar, nVar.f214980y1);
                        m2.j(str2, "addDownloadTask, startHttpVideoStreamingDownload, result: " + iStartHttpVideoStreamingDownload + ", disableRefererHeader:" + ((Boolean) ((oh5.n) b.f237531g).getValue()).booleanValue(), null);
                        if (iStartHttpVideoStreamingDownload != 0) {
                            concurrentHashMap.remove(nVar.field_mediaId);
                        }
                    } else {
                        m2.j(str2, "download task has already add", null);
                        iStartHttpVideoStreamingDownload = 0;
                    }
                    if (iStartHttpVideoStreamingDownload != 0) {
                        m2.s(str3, "startDownload, addDownloadTask fail", null);
                        ReentrantLock reentrantLock3 = f237521h;
                        reentrantLock3.lock();
                        try {
                            f237522i.put(downloadId, Boolean.FALSE);
                            HashSet hashSet = (HashSet) f237523m.get(downloadId);
                            Set setV0 = hashSet != null ? n0.V0(hashSet) : null;
                            if (setV0 != null) {
                                Iterator it = setV0.iterator();
                                while (it.hasNext()) {
                                    di5.l lVar2 = (di5.l) ((WeakReference) it.next()).get();
                                    if (lVar2 != null) {
                                        lVar2.invoke(Boolean.FALSE);
                                    }
                                }
                                return;
                            }
                            return;
                        } finally {
                            reentrantLock3.unlock();
                        }
                    }
                    reentrantLock.lock();
                    try {
                        map.put(downloadId, zVar2);
                        HashMap map2 = f237520g;
                        Object hashSet2 = map2.get(downloadId);
                        if (hashSet2 == null) {
                            hashSet2 = new HashSet();
                            map2.put(downloadId, hashSet2);
                        }
                        ((HashSet) hashSet2).add(Integer.valueOf(caller.hashCode()));
                    } finally {
                    }
                } finally {
                    reentrantLock2.unlock();
                }
            } else {
                str2 = "MicroMsg.AppBrandCdnService";
                str3 = "MicroMsg.AppBrand.ThumbCdnDownloadManager";
                objArr = null;
            }
            b bVar2 = b.f237528d;
            m2.j(str2, "requestVideoData, mediaId: " + downloadId + ", offset: " + j16 + ", length: " + j17 + ", durationMs: 0", objArr);
            m2.j(str3, "startDownload, requestVideoData, downloadId: " + downloadId + ", offset: " + j16 + ", length: " + j17 + " result:" + CdnLogic.requestVideoData(downloadId, j16, j17, 0), null);
        } finally {
        }
    }

    public final void b(Object caller, String downloadId) {
        kotlin.jvm.internal.o.g(caller, "caller");
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        ReentrantLock reentrantLock = f237518e;
        reentrantLock.lock();
        HashMap map = f237519f;
        try {
            if (((z) map.get(downloadId)) == null) {
                return;
            }
            HashMap map2 = f237520g;
            HashSet hashSet = (HashSet) map2.get(downloadId);
            boolean z16 = false;
            if (hashSet != null && true == hashSet.remove(Integer.valueOf(caller.hashCode()))) {
                z16 = true;
            }
            if (z16) {
                if (!hashSet.isEmpty()) {
                    m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "stopDownload, callersSet is not empty", null);
                    return;
                }
                reentrantLock.unlock();
                if (b.f237528d.a(downloadId) != 0) {
                    m2.s("MicroMsg.AppBrand.ThumbCdnDownloadManager", "stopDownload, cancelDownloadTask fail", null);
                }
                ReentrantLock reentrantLock2 = f237521h;
                reentrantLock2.lock();
                try {
                    f237522i.remove(downloadId);
                    HashSet hashSet2 = (HashSet) f237523m.get(downloadId);
                    if (hashSet2 != null) {
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                            if (lVar != null) {
                                lVar.invoke(Boolean.FALSE);
                            }
                        }
                    }
                    reentrantLock.lock();
                    try {
                        map2.remove(downloadId);
                    } finally {
                    }
                } finally {
                    reentrantLock2.unlock();
                }
            }
        } finally {
        }
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "onFinish, mediaId: " + str + ", ret: " + i16, null);
        if (str == null || gVar == null) {
            return;
        }
        boolean z16 = i16 == 0;
        ReentrantLock reentrantLock = f237521h;
        reentrantLock.lock();
        try {
            f237522i.put(str, Boolean.valueOf(z16));
            HashSet hashSet = (HashSet) f237523m.remove(str);
            Set setV0 = hashSet != null ? n0.V0(hashSet) : null;
            if (setV0 != null) {
                Iterator it = setV0.iterator();
                while (it.hasNext()) {
                    di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                    if (lVar != null) {
                        lVar.invoke(Boolean.valueOf(z16));
                    }
                }
            }
            long j16 = gVar.field_fileLength;
            if (z16) {
                ReentrantLock reentrantLock2 = f237524n;
                reentrantLock2.lock();
                try {
                    HashSet hashSet2 = (HashSet) f237525o.remove(str);
                    if (hashSet2 != null) {
                        Iterator it5 = hashSet2.iterator();
                        while (it5.hasNext()) {
                            di5.p pVar = (di5.p) ((WeakReference) it5.next()).get();
                            if (pVar != null) {
                                pVar.invoke(Long.valueOf(j16), Long.valueOf(j16));
                            }
                        }
                    }
                } finally {
                    reentrantLock2.unlock();
                }
            }
            if (b.f237528d.a(str) != 0) {
                m2.s("MicroMsg.AppBrand.ThumbCdnDownloadManager", "onFinish, cancelDownloadTask fail", null);
            }
            ReentrantLock reentrantLock3 = f237518e;
            reentrantLock3.lock();
            try {
                f237520g.remove(str);
            } finally {
                reentrantLock3.unlock();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        if (str == null) {
            return;
        }
        ReentrantLock reentrantLock = f237521h;
        reentrantLock.lock();
        try {
            f237522i.put(str, Boolean.TRUE);
            HashSet hashSet = (HashSet) f237523m.get(str);
            Set setV0 = hashSet != null ? n0.V0(hashSet) : null;
            if (setV0 != null) {
                Iterator it = setV0.iterator();
                while (it.hasNext()) {
                    di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                    }
                }
            }
            ReentrantLock reentrantLock2 = f237524n;
            reentrantLock2.lock();
            HashMap map = f237525o;
            try {
                HashSet hashSet2 = j16 >= j17 ? (HashSet) map.remove(str) : (HashSet) map.get(str);
                if (hashSet2 != null) {
                    Iterator it5 = hashSet2.iterator();
                    while (it5.hasNext()) {
                        di5.p pVar = (di5.p) ((WeakReference) it5.next()).get();
                        if (pVar != null) {
                            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
                        }
                    }
                }
                ReentrantLock reentrantLock3 = f237518e;
                reentrantLock3.lock();
                try {
                    z zVar = (z) f237519f.get(str);
                    if (zVar == null) {
                        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "onProgress, taskInfo is null", null);
                    } else {
                        zVar.f237593a = j16;
                        zVar.f237594b = j17;
                    }
                } finally {
                    reentrantLock3.unlock();
                }
            } finally {
                reentrantLock2.unlock();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "onDataAvailable, mediaId: " + str + ", offset: " + j16 + ", length: " + j17, null);
        if (str == null) {
            return;
        }
        ReentrantLock reentrantLock = f237521h;
        reentrantLock.lock();
        try {
            f237522i.put(str, Boolean.TRUE);
            HashSet hashSet = (HashSet) f237523m.get(str);
            Set setV0 = hashSet != null ? n0.V0(hashSet) : null;
            if (setV0 != null) {
                Iterator it = setV0.iterator();
                while (it.hasNext()) {
                    di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "onMoovReady, mediaId: " + str + ", m3u8: " + str2, null);
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "onMoovReady, mediaId: " + str + ", offset: " + j16 + ", length: " + j17, null);
        if (str == null) {
            return;
        }
        ReentrantLock reentrantLock = f237521h;
        reentrantLock.lock();
        try {
            f237522i.put(str, Boolean.TRUE);
            HashSet hashSet = (HashSet) f237523m.get(str);
            Set setV0 = hashSet != null ? n0.V0(hashSet) : null;
            if (setV0 != null) {
                Iterator it = setV0.iterator();
                while (it.hasNext()) {
                    di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        m2.j("MicroMsg.AppBrand.ThumbCdnDownloadManager", "decodePrepareResponse, mediaId: " + str, null);
        return new byte[0];
    }
}
