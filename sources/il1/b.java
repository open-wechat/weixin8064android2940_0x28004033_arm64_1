package il1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jl1.d f270800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270801e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jl1.e f270802f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f270803g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ jl1.b f270804h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f270805i;

    public b(jl1.d dVar, boolean z16, jl1.e eVar, long j16, jl1.b bVar, Object obj) {
        this.f270800d = dVar;
        this.f270801e = z16;
        this.f270802f = eVar;
        this.f270803g = j16;
        this.f270804h = bVar;
        this.f270805i = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl1.d dVar = this.f270800d;
        boolean z16 = dVar.f280860c;
        jl1.e eVar = this.f270802f;
        long j16 = this.f270803g;
        if (z16 && !this.f270801e && !eVar.f280863a) {
            m2.s("MicroMsg.WebPrefetcherHttpDownloadManager", "downloadUrlInner failed and retry, session: %d, url: %s", Long.valueOf(j16), dVar.f280858a);
            d.b(j16, dVar, this.f270804h, true);
            return;
        }
        ArrayList<jl1.b> arrayList = (ArrayList) d.f270810a.remove(dVar.f280858a);
        if (arrayList != null) {
            m2.j("MicroMsg.WebPrefetcherHttpDownloadManager", "downloadUrl onCompleted session: %s, url: %s, callbackList size: %s", Long.valueOf(j16), dVar.f280858a, Integer.valueOf(arrayList.size()));
            for (jl1.b bVar : arrayList) {
                o.e(bVar, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.webprefetcher.downloader.base.WebPrefetcherHttpDownloadListener<T of com.tencent.mm.plugin.brandservice.webprefetcher.downloader.WebPrefetcherHttpDownloadManager.downloadUrlInner.<no name provided>.onCompleted.<no name provided>.run$lambda$1>");
                bVar.a(this.f270805i, eVar);
            }
        }
    }
}
