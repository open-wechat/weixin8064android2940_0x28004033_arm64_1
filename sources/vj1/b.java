package vj1;

import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class b extends hj0.a {
    @Override // hj0.a, hj0.d
    public String a(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return ((a) url.f356742a).getPath();
    }

    @Override // hj0.d
    public tj0.f c(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        String path = ((a) url.f356742a).getPath();
        if (w6.k(path)) {
            return tj0.f.c(path, null);
        }
        return null;
    }

    @Override // hj0.d
    public boolean d(sj0.a url, rj0.g gVar, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.d
    public boolean e(sj0.a url, rj0.i httpResponse, rj0.g gVar, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(httpResponse, "httpResponse");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return true;
    }
}
