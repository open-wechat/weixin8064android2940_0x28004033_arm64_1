package dk5;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import ph5.p0;
import ti5.v1;

/* loaded from: classes14.dex */
public abstract class t implements s {
    @Override // dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return null;
    }

    @Override // dk5.s
    public Set b() {
        i iVar = i.f212239p;
        int i16 = tk5.l.f365336a;
        Collection collectionF = f(iVar, tk5.j.f365334d);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionF) {
            if (obj instanceof v1) {
                sj5.g name = ((wi5.v) ((v1) obj)).getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // dk5.s
    public Set c() {
        return null;
    }

    @Override // dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return p0.f327427d;
    }

    @Override // dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return p0.f327427d;
    }

    @Override // dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return p0.f327427d;
    }

    @Override // dk5.s
    public Set g() {
        i iVar = i.f212240q;
        int i16 = tk5.l.f365336a;
        Collection collectionF = f(iVar, tk5.j.f365334d);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionF) {
            if (obj instanceof v1) {
                sj5.g name = ((wi5.v) ((v1) obj)).getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
