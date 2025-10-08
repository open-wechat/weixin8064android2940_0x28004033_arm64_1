package pu4;

import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class b extends hj0.a {
    @Override // hj0.a, hj0.d
    public String a(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        i iVar = i.f330806a;
        String str = i.f330810e;
        w6.v(str);
        return str + ((a) url.f356742a).f330795d.f397704d;
    }

    @Override // hj0.d
    public tj0.f c(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        String strA = a(url, opts, reaper);
        if (w6.k(strA)) {
            return tj0.f.c(strA, null);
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
