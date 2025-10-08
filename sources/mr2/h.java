package mr2;

import java.util.Map;

/* loaded from: classes12.dex */
public final class h extends fw4.c {

    /* renamed from: e */
    public final oh5.g f306329e = oh5.h.a(e.f306326d);

    /* renamed from: f */
    public final oh5.g f306330f = oh5.h.a(new g(this));

    public static final fw4.b a(h hVar, md0.v vVar, boolean z16) {
        fw4.b bVar = (fw4.b) ((Map) ((oh5.n) hVar.f306329e).getValue()).get(vVar);
        if (bVar != null) {
            return bVar;
        }
        if (!z16) {
            return null;
        }
        d dVar = new d(vVar);
        ((Map) ((oh5.n) hVar.f306329e).getValue()).put(vVar, dVar);
        return dVar;
    }
}
