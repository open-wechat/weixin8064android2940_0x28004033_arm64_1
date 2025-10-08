package dv0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class c0 {

    /* renamed from: a */
    public static final c0 f216265a = new c0();

    /* renamed from: b */
    public static final Map f216266b = new LinkedHashMap();

    public static /* synthetic */ void b(c0 c0Var, g73.a aVar, int i16, int i17, String str, boolean z16, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            z16 = false;
        }
        c0Var.a(aVar, i16, i17, str, z16);
    }

    public final void a(g73.a msgIdTalker, int i16, int i17, String str, boolean z16) {
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        Map map = f216266b;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        if (str == null) {
            str = "no msg";
        }
        map.put(msgIdTalker, new oh5.o(numValueOf, numValueOf2, str));
        if (z16) {
            ((ll.o) ((i73.i) bv4.n0.c(i73.i.class))).getClass();
            ah0.v.P("AndroidSendMsgFailReport", false, new jl.d(null, msgIdTalker, jl.f.f280836i.a()), 5000L, 2, null);
        }
    }
}
