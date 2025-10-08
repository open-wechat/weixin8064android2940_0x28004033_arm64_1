package bv4;

import com.tencent.mm.support.feature_service.ServiceNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class y {

    /* renamed from: a */
    public final Map f18444a = new ConcurrentHashMap(64);

    /* renamed from: b */
    public final Object[] f18445b = {null};

    /* renamed from: c */
    public final Object[] f18446c = {null};

    public final m a(Class cls) throws ServiceNotFoundException {
        Map map = this.f18444a;
        m mVar = (m) ((ConcurrentHashMap) map).get(cls);
        if (mVar != null) {
            return mVar;
        }
        Iterable iterableAll = ((zq.c) zq.g.f(cls)).all();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((zq.e) iterableAll).iterator();
        while (it.hasNext()) {
            arrayList.add((zq.q) it.next());
        }
        if (arrayList.isEmpty()) {
            throw new ServiceNotFoundException("No FeatureService with api class '" + cls.getName() + "' register on current process.");
        }
        if (arrayList.size() <= 1) {
            m mVar2 = (m) ((zq.q) arrayList.get(0)).get();
            if (mVar2 != null) {
                ((ConcurrentHashMap) map).put(cls, (w) mVar2);
            }
            return mVar2;
        }
        throw new ServiceNotFoundException("More than one FeatureService implement '" + cls.getName() + "' on current process: " + arrayList);
    }
}
