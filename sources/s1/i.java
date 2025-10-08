package s1;

import java.util.LinkedHashMap;
import java.util.Map;
import ph5.c1;

/* loaded from: classes10.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final i f351393d = new i();

    public i() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 Saver = (c0) obj;
        p it = (p) obj2;
        kotlin.jvm.internal.o.g(Saver, "$this$Saver");
        kotlin.jvm.internal.o.g(it, "it");
        Map mapR = c1.r(it.f351410a);
        for (l lVar : ((LinkedHashMap) it.f351411b).values()) {
            lVar.getClass();
            if (lVar.f351397b) {
                mapR.put(lVar.f351396a, ((u) lVar.f351398c).a());
            }
        }
        return mapR;
    }
}
