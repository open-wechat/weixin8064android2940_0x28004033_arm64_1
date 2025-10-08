package ra;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public final class h implements ComponentContainer {

    /* renamed from: a, reason: collision with root package name */
    public final Set f343674a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f343675b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentContainer f343676c;

    public h(Iterable iterable, ComponentContainer componentContainer) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Dependency dependency = (Dependency) it.next();
            dependency.getClass();
            hashSet.add(dependency.f26280a);
        }
        this.f343674a = Collections.unmodifiableSet(hashSet);
        this.f343675b = Collections.unmodifiableSet(hashSet2);
        this.f343676c = componentContainer;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Object get(Class cls) {
        if (this.f343674a.contains(cls)) {
            return this.f343676c.get(cls);
        }
        throw new IllegalArgumentException(String.format("Requesting %s is not allowed.", cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Provider getProvider(Class cls) {
        if (this.f343675b.contains(cls)) {
            return this.f343676c.getProvider(cls);
        }
        throw new IllegalArgumentException(String.format("Requesting Provider<%s> is not allowed.", cls));
    }
}
