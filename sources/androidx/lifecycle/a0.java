package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public n f7273a;

    /* renamed from: b, reason: collision with root package name */
    public final v f7274b;

    public a0(x xVar, n nVar) {
        v reflectiveGenericLifecycleObserver;
        Map map = c0.f7289a;
        boolean z16 = xVar instanceof v;
        boolean z17 = xVar instanceof h;
        if (z16 && z17) {
            reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((h) xVar, (v) xVar);
        } else if (z17) {
            reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((h) xVar, null);
        } else if (z16) {
            reflectiveGenericLifecycleObserver = (v) xVar;
        } else {
            Class<?> cls = xVar.getClass();
            if (c0.c(cls) == 2) {
                List list = (List) ((HashMap) c0.f7290b).get(cls);
                if (list.size() == 1) {
                    c0.a((Constructor) list.get(0), xVar);
                    reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(null);
                } else {
                    j[] jVarArr = new j[list.size()];
                    for (int i16 = 0; i16 < list.size(); i16++) {
                        c0.a((Constructor) list.get(i16), xVar);
                        jVarArr[i16] = null;
                    }
                    reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(jVarArr);
                }
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(xVar);
            }
        }
        this.f7274b = reflectiveGenericLifecycleObserver;
        this.f7273a = nVar;
    }

    public void a(y yVar, m mVar) {
        n nVarH = mVar.h();
        n nVar = this.f7273a;
        if (nVarH != null && nVarH.compareTo(nVar) < 0) {
            nVar = nVarH;
        }
        this.f7273a = nVar;
        this.f7274b.onStateChanged(yVar, mVar);
        this.f7273a = nVarH;
    }
}
