package u42;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class f extends HashMap {

    /* renamed from: d, reason: collision with root package name */
    public final int f369884d;

    public f(int i16) {
        this.f369884d = i16;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized void clear() {
        m2.j("Finder.FinderFeedControllerStore", "clear(" + hashCode() + ')', null);
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object put(Object obj, Object obj2) {
        m2.j("Finder.FinderFeedControllerStore", "put(" + hashCode() + ") ,FinderFeedController(" + this.f369884d + ") " + obj, null);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object remove(Object obj) {
        m2.j("Finder.FinderFeedControllerStore", "remove(" + hashCode() + ") " + obj, null);
        return super.remove(obj);
    }
}
