package t64;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class l extends AbsTPAssetResourceLoader {

    /* renamed from: d, reason: collision with root package name */
    public final u f361804d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f361805e;

    /* renamed from: f, reason: collision with root package name */
    public final String f361806f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f361807g;

    /* renamed from: h, reason: collision with root package name */
    public long f361808h;

    public l(u downloader) {
        kotlin.jvm.internal.o.g(downloader, "downloader");
        this.f361804d = downloader;
        this.f361805e = new AtomicInteger(0);
        String str = "MicroMsg.DownloaderTPAssetResourceLoader@" + hashCode();
        this.f361806f = str;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f361807g = concurrentHashMap;
        this.f361808h = -1L;
        String strF = ((k) downloader).f();
        kotlin.jvm.internal.o.d(strF);
        concurrentHashMap.put(strF, downloader);
        m2.j(str, "<init>, downloader=" + downloader.hashCode(), null);
    }

    public final void a(u downloader) {
        kotlin.jvm.internal.o.g(downloader, "downloader");
        ConcurrentHashMap concurrentHashMap = this.f361807g;
        k kVar = (k) downloader;
        String strF = kVar.f();
        kotlin.jvm.internal.o.d(strF);
        concurrentHashMap.put(strF, downloader);
        m2.j(this.f361806f, "switchDefine id:" + kVar.f() + " downloader:" + downloader.hashCode(), null);
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        m2.j(this.f361806f, "getContentType: fileId=" + i16 + ", fileKey=" + str, null);
        return MimeTypes.VIDEO_MP4;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        u uVar = (u) this.f361807g.get(str);
        String str2 = this.f361806f;
        if (uVar == null) {
            m2.s(str2, "getDataFilePath: fileId=" + i16 + ", fileKey=" + str + " return for downloader.", null);
            return "";
        }
        m2.j(str2, "getDataFilePath: fileId=" + i16 + ", fileKey=" + str, null);
        String strI = w6.i(((k) uVar).n(), false);
        return strI == null ? "" : strI;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        u uVar = (u) this.f361807g.get(str);
        String str2 = this.f361806f;
        if (uVar == null) {
            m2.s(str2, "getDataTotalSize: fileId=" + i16 + ", fileKey=" + str + " return for downloader.", null);
            return 0L;
        }
        k kVar = (k) uVar;
        if (this.f361808h != kVar.g()) {
            m2.j(str2, "getDataTotalSize: fileId=" + i16 + ", fileKey=" + str + ", length=" + kVar.g() + ", downloader=" + uVar.hashCode(), null);
            this.f361808h = kVar.g();
        }
        return kVar.g();
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onReadData(int i16, String fileName, String fileKey, long j16, long j17) {
        long jMin;
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(fileKey, "fileKey");
        u uVar = (u) this.f361807g.get(fileKey);
        if (uVar == null) {
            m2.s(this.f361806f, "onReadData: fileId=" + i16 + ", fileKey=" + fileKey + " return for downloader.", null);
            return 0;
        }
        k kVar = (k) uVar;
        if (kVar.h()) {
            jMin = j17;
        } else {
            String strF = kVar.f();
            long[] jArr = kVar.f361794p;
            CdnLogic.queryContinuousSize(strF, j16, jArr);
            jMin = Math.min(jArr[0], j17);
        }
        m2.j(this.f361806f, "onReadData: fileId=" + i16 + ", fileKey=" + fileKey + ", checkAvailable(" + j16 + ", " + j17 + ")=" + jMin, null);
        if (jMin >= j17) {
            return (int) j17;
        }
        if (!kVar.f361796r.get()) {
            synchronized (kVar.f361792n) {
                if (kVar.f361787i || !kVar.f361791m.contains("0_-1")) {
                    HashSet hashSet = kVar.f361791m;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(j16);
                    sb6.append('_');
                    sb6.append(j17);
                    if (hashSet.add(sb6.toString())) {
                        m2.j(kVar.f361780b, "request(" + j16 + ", " + j17 + "), mediaId=" + kVar.f(), null);
                        kVar.f361781c.post(new i(kVar, j16, j17));
                        kVar.f361796r.set(true);
                    }
                }
            }
        }
        return (int) jMin;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String fileName, String fileKey, long j16, long j17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(fileKey, "fileKey");
        m2.j(this.f361806f, "onStartReadData: fileId=" + i16 + ", fileKey=" + fileKey + ", " + j16 + '-' + j17 + ", path=" + ((k) this.f361804d).n(), null);
        return this.f361805e.incrementAndGet();
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String fileName, String str, int i17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        m2.j(this.f361806f, "onStopReadData: fileId=" + i16 + ", fileKey=" + str + ", requestId=" + i17, null);
        return this.f361805e.get();
    }
}
