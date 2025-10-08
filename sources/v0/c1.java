package v0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class c1 implements f0 {

    /* renamed from: a */
    public final b1 f377398a;

    public c1(b1 config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f377398a = config;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c1) {
            if (kotlin.jvm.internal.o.b(this.f377398a, ((c1) obj).f377398a)) {
                return true;
            }
        }
        return false;
    }

    @Override // v0.f0, v0.o
    /* renamed from: f */
    public b4 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        b1 b1Var = this.f377398a;
        Map map = b1Var.f377385b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ph5.b1.c(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            a1 a1Var = (a1) entry.getValue();
            a1Var.getClass();
            di5.l convertToVector = ((w2) converter).f377644a;
            kotlin.jvm.internal.o.g(convertToVector, "convertToVector");
            linkedHashMap.put(key, new oh5.l(convertToVector.invoke(a1Var.f377357a), a1Var.f377358b));
        }
        int i16 = b1Var.f377384a;
        b1Var.getClass();
        return new b4(linkedHashMap, i16, 0);
    }

    public int hashCode() {
        return this.f377398a.hashCode();
    }
}
