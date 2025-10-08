package m54;

import com.tencent.mm.vfs.w6;
import fj0.h;
import ij0.i;
import kotlin.jvm.internal.o;
import rg0.j1;
import rj.k;
import rj0.g;
import tj0.f;

/* loaded from: classes4.dex */
public final class a extends hj0.a {
    @Override // hj0.a, hj0.d
    public String a(sj0.a url, i opts, h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        String url2 = ((b) url.f356742a).f302732d;
        o.g(url2, "url");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().e() + "textstatus/");
        sb6.append("icon");
        String string = sb6.toString();
        if (!w6.k(string)) {
            w6.v(string);
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        sb7.append('/');
        byte[] bytes = url2.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        sb7.append(k.g(bytes));
        return sb7.toString();
    }

    @Override // hj0.d
    public f c(sj0.a url, i opts, h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        String strA = a(url, opts, reaper);
        boolean zK = w6.k(strA);
        url.toString();
        if (zK) {
            return f.c(strA, null);
        }
        return null;
    }

    @Override // hj0.d
    public boolean d(sj0.a url, g gVar, i opts, h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.d
    public boolean e(sj0.a url, rj0.i httpResponse, g gVar, i opts, h reaper) {
        o.g(url, "url");
        o.g(httpResponse, "httpResponse");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return true;
    }
}
