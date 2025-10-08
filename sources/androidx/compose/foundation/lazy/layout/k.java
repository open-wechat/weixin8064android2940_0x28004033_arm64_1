package androidx.compose.foundation.lazy.layout;

import j1.p4;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a */
    public final s1.h f6087a;

    /* renamed from: b */
    public final di5.a f6088b;

    /* renamed from: c */
    public final Map f6089c;

    /* renamed from: d */
    public i3.f f6090d;

    /* renamed from: e */
    public long f6091e;

    public k(s1.h saveableStateHolder, di5.a itemProvider) {
        kotlin.jvm.internal.o.g(saveableStateHolder, "saveableStateHolder");
        kotlin.jvm.internal.o.g(itemProvider, "itemProvider");
        this.f6087a = saveableStateHolder;
        this.f6088b = itemProvider;
        this.f6089c = new LinkedHashMap();
        this.f6090d = new i3.g(0.0f, 0.0f);
        this.f6091e = i3.d.b(0, 0, 0, 0, 15, null);
    }

    public final di5.p a(int i16, Object key) {
        kotlin.jvm.internal.o.g(key, "key");
        Map map = this.f6089c;
        j jVar = (j) ((LinkedHashMap) map).get(key);
        Object objA = ((l) this.f6088b.invoke()).a(i16);
        if (jVar != null && ((Number) ((p4) jVar.f6084c).getValue()).intValue() == i16 && kotlin.jvm.internal.o.b(jVar.f6083b, objA)) {
            di5.p pVar = jVar.f6085d;
            if (pVar != null) {
                return pVar;
            }
            q1.a aVarC = q1.i.c(1403994769, true, new i(jVar.f6086e, jVar));
            jVar.f6085d = aVarC;
            return aVarC;
        }
        j jVar2 = new j(this, i16, key, objA);
        map.put(key, jVar2);
        di5.p pVar2 = jVar2.f6085d;
        if (pVar2 != null) {
            return pVar2;
        }
        q1.a aVarC2 = q1.i.c(1403994769, true, new i(jVar2.f6086e, jVar2));
        jVar2.f6085d = aVarC2;
        return aVarC2;
    }

    public final Object b(Object obj) {
        j jVar = (j) ((LinkedHashMap) this.f6089c).get(obj);
        if (jVar != null) {
            return jVar.f6083b;
        }
        l lVar = (l) this.f6088b.invoke();
        Integer num = (Integer) lVar.b().get(obj);
        if (num != null) {
            return lVar.a(num.intValue());
        }
        return null;
    }
}
