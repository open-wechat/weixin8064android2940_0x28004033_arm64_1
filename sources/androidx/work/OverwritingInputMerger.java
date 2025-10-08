package androidx.work;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t5.l;
import t5.m;
import t5.q;

/* loaded from: classes11.dex */
public final class OverwritingInputMerger extends q {
    @Override // t5.q
    public m a(List list) throws Throwable {
        l lVar = new l();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(((m) it.next()).f361501a));
        }
        lVar.a(map);
        m mVar = new m(lVar.f361499a);
        m.d(mVar);
        return mVar;
    }
}
