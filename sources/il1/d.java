package il1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f270810a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final jl1.a f270811b = f.f270819a;

    public static final void a(jl1.d downloadRequest, jl1.b downloadListener) {
        o.g(downloadRequest, "downloadRequest");
        o.g(downloadListener, "downloadListener");
        ((t0) t0.f344539d).h(new a(downloadRequest, downloadListener, System.currentTimeMillis()), "MicroMsg.WebPrefetcherHttpDownloadManager");
    }

    public static final void b(long j16, jl1.d dVar, jl1.b bVar, boolean z16) {
        c cVar = new c(bVar, dVar, z16, j16);
        String str = dVar.f280858a;
        o.e(f270811b, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.webprefetcher.downloader.base.IWebPrefetcherHttpDownloader<T of com.tencent.mm.plugin.brandservice.webprefetcher.downloader.WebPrefetcherHttpDownloadManager.downloadUrlInner>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = dVar.f280858a;
        String strI = w6.i(dVar.f280859b.t(), true);
        String str3 = strI + ".fd";
        m2.j("MicroMsg.WebPrefetcherHttpDownloader", "downloadUrl session: %s, url: %s, savedPath: %s, downloadRequest: %s", Long.valueOf(jCurrentTimeMillis), dVar.f280858a, strI, dVar);
        aj4.d.a(str2, str3, new e(dVar, cVar, str3, jCurrentTimeMillis, strI, str2));
    }
}
