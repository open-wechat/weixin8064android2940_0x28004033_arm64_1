package up;

import bv4.n0;
import com.tencent.mm.vfs.w6;
import ij0.i;
import kotlin.jvm.internal.o;
import qt1.s;

/* loaded from: classes10.dex */
public final class c extends hj0.a {

    /* renamed from: b, reason: collision with root package name */
    public static final b f374646b = new b(null);

    @Override // hj0.a, hj0.d
    public String a(sj0.a url, i opts, fj0.h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        StringBuilder sb6 = new StringBuilder();
        b bVar = f374646b;
        String str = ((gz.g) ((s) n0.c(s.class))).fa().v() + "emoji/";
        String str2 = ((a) url.f356742a).f374645d.field_productID;
        o.f(str2, "getProductID(...)");
        sb6.append(bVar.a(str, str2, ""));
        sb6.append("_panel_enable");
        return sb6.toString();
    }

    @Override // hj0.d
    public tj0.f c(sj0.a url, i opts, fj0.h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        StringBuilder sb6 = new StringBuilder();
        b bVar = f374646b;
        String str = ((gz.g) ((s) n0.c(s.class))).fa().v() + "emoji/";
        String str2 = ((a) url.f356742a).f374645d.field_productID;
        o.f(str2, "getProductID(...)");
        sb6.append(bVar.a(str, str2, ""));
        sb6.append("_panel_enable");
        String string = sb6.toString();
        if (w6.k(string)) {
            return tj0.f.c(string, null);
        }
        return null;
    }

    @Override // hj0.d
    public boolean d(sj0.a url, rj0.g gVar, i opts, fj0.h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.d
    public boolean e(sj0.a url, rj0.i httpResponse, rj0.g gVar, i opts, fj0.h reaper) {
        o.g(url, "url");
        o.g(httpResponse, "httpResponse");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return true;
    }
}
