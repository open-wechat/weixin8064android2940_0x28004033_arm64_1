package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

@Deprecated
/* loaded from: classes11.dex */
class ReflectiveGenericLifecycleObserver implements v {

    /* renamed from: d, reason: collision with root package name */
    public final Object f7262d;

    /* renamed from: e, reason: collision with root package name */
    public final b f7263e;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f7262d = obj;
        this.f7263e = d.f7291c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMap map = (HashMap) this.f7263e.f7277a;
        List list = (List) map.get(mVar);
        Object obj = this.f7262d;
        b.a(list, yVar, mVar, obj);
        b.a((List) map.get(m.ON_ANY), yVar, mVar, obj);
    }
}
