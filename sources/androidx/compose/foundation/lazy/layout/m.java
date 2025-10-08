package androidx.compose.foundation.lazy.layout;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import o2.k2;
import o2.l2;

/* loaded from: classes11.dex */
public final class m implements l2 {

    /* renamed from: a, reason: collision with root package name */
    public final k f6092a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f6093b;

    public m(k factory) {
        kotlin.jvm.internal.o.g(factory, "factory");
        this.f6092a = factory;
        this.f6093b = new LinkedHashMap();
    }

    @Override // o2.l2
    public boolean a(Object obj, Object obj2) {
        k kVar = this.f6092a;
        return kotlin.jvm.internal.o.b(kVar.b(obj), kVar.b(obj2));
    }

    @Override // o2.l2
    public void b(k2 slotIds) {
        kotlin.jvm.internal.o.g(slotIds, "slotIds");
        Map map = this.f6093b;
        ((LinkedHashMap) map).clear();
        Iterator it = slotIds.iterator();
        while (it.hasNext()) {
            Object objB = this.f6092a.b(it.next());
            Integer num = (Integer) ((LinkedHashMap) map).get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                map.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }
}
