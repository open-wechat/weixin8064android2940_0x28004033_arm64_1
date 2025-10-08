package r63;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import j63.f;
import j63.p;
import j63.q;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import q63.d;

/* loaded from: classes14.dex */
public final class a extends AbsTPAssetResourceLoader {

    /* renamed from: d, reason: collision with root package name */
    public final p f342857d;

    /* renamed from: e, reason: collision with root package name */
    public final i63.a f342858e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicInteger f342859f;

    /* renamed from: g, reason: collision with root package name */
    public final b f342860g;

    /* renamed from: h, reason: collision with root package name */
    public final d f342861h;

    public a(p onePlayContext, o63.d mediaSource, f fVar) {
        o.g(onePlayContext, "onePlayContext");
        o.g(mediaSource, "mediaSource");
        this.f342857d = onePlayContext;
        this.f342858e = ((q) onePlayContext).e();
        this.f342859f = new AtomicInteger(1);
        this.f342860g = new b();
        this.f342861h = new d(onePlayContext, mediaSource, fVar);
    }

    public final String a() {
        return ((q) this.f342857d).f("MMMarsDownloaderProxy");
    }

    public final void b() {
        d dVar = this.f342861h;
        p63.a aVar = dVar.f325285i;
        p63.a aVar2 = p63.a.f325275g;
        if (aVar == aVar2) {
            m2.s(dVar.b(), "startDownload return for state:" + dVar.f325285i, null);
            return;
        }
        if (aVar != p63.a.f325272d && aVar != p63.a.f325273e) {
            dVar.d();
            dVar.a(aVar2);
        } else {
            m2.s(dVar.b(), "startDownload return for state:" + dVar.f325285i, null);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String fileName, String str) {
        o.g(fileName, "fileName");
        m2.j(p.a(this.f342857d, null, 1, null), "getContentType() fileId:" + i16 + ", fileKey:" + str + " contentType:video/mp4", null);
        return MimeTypes.VIDEO_MP4;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String fileName, String str) {
        o.g(fileName, "fileName");
        String filePath = this.f342858e.getFilePath();
        String strI = w6.i(filePath, false);
        m2.j(a(), "getDataFilePath(), dataFilePath:" + strI + " isExists:" + w6.k(strI) + " mediaInfoPath:" + filePath, null);
        return strI;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String fileName, String str) {
        o.g(fileName, "fileName");
        long jC = this.f342858e.c();
        m2.j(a(), "getDataTotalSize() fileId:" + i16 + ", fileKey:" + str + " dataTotalSize:" + jC, null);
        return jC;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0311  */
    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onReadData(int r27, java.lang.String r28, java.lang.String r29, long r30, long r32) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r63.a.onReadData(int, java.lang.String, java.lang.String, long, long):int");
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String fileName, String str, long j16, long j17) {
        o.g(fileName, "fileName");
        int andIncrement = this.f342859f.getAndIncrement();
        m2.j(a(), "onStartReadData, requestId: " + andIncrement, null);
        this.f342861h.c();
        return andIncrement;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String fileName, String str, int i17) {
        o.g(fileName, "fileName");
        m2.j(a(), "onStopReadData() fileId:" + i16 + ", fileKey:" + str + ", requestId:" + i17, null);
        return 0;
    }
}
