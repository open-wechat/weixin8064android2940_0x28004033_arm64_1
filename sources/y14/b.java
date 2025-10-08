package y14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import fj0.h;
import ij0.i;
import java.io.IOException;
import kotlin.jvm.internal.o;
import rj.k;
import rj0.g;
import v14.c0;
import v14.w;

/* loaded from: classes4.dex */
public final class b extends hj0.a {
    @Override // hj0.a, hj0.d
    public String a(sj0.a url, i opts, h reaper) throws IOException {
        String strE;
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        c0 c0Var = c0.f377846a;
        Object obj = url.f356742a;
        String str = ((e) obj).f428743d.f413917d;
        String str2 = ((e) obj).f428744e;
        if (str == null) {
            strE = "";
        } else {
            String strConcat = c0Var.a(str2).concat("pic/");
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            strE = c0Var.e(strConcat, k.g(bytes));
        }
        c0Var.b(strE, true);
        return strE;
    }

    @Override // hj0.d
    public tj0.f c(sj0.a url, i opts, h reaper) throws IOException {
        String strConcat;
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        String strA = a(url, opts, reaper);
        boolean zK = w6.k(strA);
        m2.j("MicroMsg.StoryLoader", "url " + url + " and path " + strA + " ret " + zK, null);
        if (zK) {
            return tj0.f.c(strA, null);
        }
        String str = ((e) url.f356742a).f428743d.f413917d;
        if (str == null) {
            strConcat = "";
        } else {
            String strI = w6.i(w.f377876t.b() + str + ".p", true);
            o.d(strI);
            strConcat = strI.concat(".u");
        }
        boolean zK2 = w6.k(strConcat);
        m2.j("MicroMsg.StoryLoader", "thumb url " + url + " and path " + strA + " ret " + zK2, null);
        if (zK2) {
            return tj0.f.c(strConcat, null);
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
