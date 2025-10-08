package hj0;

import com.tencent.mm.sdk.platformtools.x8;
import ij0.i;
import kotlin.jvm.internal.o;
import oj0.h;
import rj.k;
import rj0.g;
import tj0.f;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a */
    public final h f262044a = new kj0.a();

    public String a(sj0.a url, i opts, fj0.h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        String string = opts.f270487c;
        if (string != null) {
            string.length();
        }
        if (string == null || string.length() == 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(xj0.b.f424066b);
            sb6.append('/');
            o.d(this.f262044a);
            sb6.append(!x8.K0(url.toString()) ? k.g(url.toString().getBytes()) : null);
            string = sb6.toString();
        }
        return (string == null || string.length() == 0) ? "" : string;
    }

    public abstract boolean b(sj0.a aVar, i iVar, fj0.h hVar);

    public abstract f c(sj0.a aVar, i iVar, fj0.h hVar);

    public abstract boolean d(sj0.a aVar, g gVar, i iVar, fj0.h hVar);

    public abstract boolean e(sj0.a aVar, rj0.i iVar, g gVar, i iVar2, fj0.h hVar);

    public abstract boolean f(sj0.a aVar, rj0.i iVar, g gVar, g gVar2, i iVar2, fj0.h hVar);
}
