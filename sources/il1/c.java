package il1;

import java.util.HashMap;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes6.dex */
public final class c implements jl1.b {

    /* renamed from: a */
    public final /* synthetic */ jl1.b f270806a;

    /* renamed from: b */
    public final /* synthetic */ jl1.d f270807b;

    /* renamed from: c */
    public final /* synthetic */ boolean f270808c;

    /* renamed from: d */
    public final /* synthetic */ long f270809d;

    public c(jl1.b bVar, jl1.d dVar, boolean z16, long j16) {
        this.f270806a = bVar;
        this.f270807b = dVar;
        this.f270808c = z16;
        this.f270809d = j16;
    }

    @Override // jl1.b
    public void a(Object obj, jl1.e downloadResult) {
        o.g(downloadResult, "downloadResult");
        ((t0) t0.f344539d).h(new b(this.f270807b, this.f270808c, downloadResult, this.f270809d, this.f270806a, obj), "MicroMsg.WebPrefetcherHttpDownloadManager");
    }

    @Override // jl1.b
    public boolean b(Object obj, int i16, HashMap headers) {
        o.g(headers, "headers");
        return this.f270806a.b(obj, i16, headers);
    }

    @Override // jl1.b
    public void c(Object obj) {
        this.f270806a.c(obj);
    }
}
