package ll2;

import ac5.n;
import ac5.p;
import bv4.w;
import kotlin.jvm.internal.o;
import ol2.k;
import ol2.l;
import ol2.r;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes11.dex */
public final class i extends w implements n {

    /* renamed from: d, reason: collision with root package name */
    public final ml2.d f298694d = new ml2.d();

    public ac5.d aa(ac5.c whichCollector, ac5.a collectWhat) {
        o.g(whichCollector, "whichCollector");
        o.g(collectWhat, "collectWhat");
        int iOrdinal = whichCollector.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? new g() : new r(collectWhat) : new ol2.f(collectWhat) : new ol2.b(collectWhat) : new l(collectWhat) : new ol2.o(collectWhat) : new k(collectWhat);
    }

    public void da(ac5.a collectWhat, JSONObject data) {
        o.g(collectWhat, "collectWhat");
        o.g(data, "data");
        h hVar = new h(data);
        ml2.d dVar = this.f298694d;
        dVar.getClass();
        dVar.b(hVar, new p(collectWhat, null, 2, null), true);
    }
}
