package th5;

import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class k extends q implements p {

    /* renamed from: d */
    public static final k f364637d = new k();

    public k() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar;
        l acc = (l) obj;
        i element = (i) obj2;
        o.g(acc, "acc");
        o.g(element, "element");
        l lVarMinusKey = acc.minusKey(element.getKey());
        m mVar = m.f364638d;
        if (lVarMinusKey == mVar) {
            return element;
        }
        int i16 = f.Y0;
        e eVar = e.f364636d;
        f fVar = (f) lVarMinusKey.get(eVar);
        if (fVar == null) {
            dVar = new d(lVarMinusKey, element);
        } else {
            l lVarMinusKey2 = lVarMinusKey.minusKey(eVar);
            if (lVarMinusKey2 == mVar) {
                return new d(element, fVar);
            }
            dVar = new d(new d(lVarMinusKey2, element), fVar);
        }
        return dVar;
    }
}
