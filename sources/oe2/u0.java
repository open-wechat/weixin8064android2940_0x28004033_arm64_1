package oe2;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.vfs.w6;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class u0 extends hj0.a {
    @Override // hj0.a, hj0.d
    public String a(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return ((q3) url.f356742a).getPath();
    }

    @Override // hj0.d
    public tj0.f c(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        String strA = a(url, opts, reaper);
        url.toString();
        w6.k(strA);
        Object obj = url.f356742a;
        q3 q3Var = (q3) obj;
        Objects.toString(q3Var.getMediaType());
        if (w6.k(strA)) {
            return tj0.f.c(strA, null);
        }
        if (!(q3Var instanceof w)) {
            obj = null;
        }
        q3 q3Var2 = (q3) obj;
        if (q3Var2 != null) {
            w wVar = (w) q3Var2;
            if (!TextUtils.equals(wVar.f319135e, wVar.f319139i)) {
                String str = j9.f96807h + ((String) ((oh5.n) wVar.f319141n).getValue());
                if (w6.k(str)) {
                    return tj0.f.c(str, null);
                }
            }
        }
        if (q3Var.getMediaType() == f40.f119622f) {
            if (w6.k(q3Var.M())) {
                return tj0.f.c(q3Var.M(), null);
            }
        } else if (w6.k(q3Var.getUrl())) {
            return tj0.f.c(q3Var.getUrl(), null);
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
