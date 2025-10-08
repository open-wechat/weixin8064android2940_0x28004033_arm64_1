package v6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import ph5.q0;

/* loaded from: classes7.dex */
public final class p implements Iterable, ei5.a {

    /* renamed from: e, reason: collision with root package name */
    public static final p f379212e = new p(q0.f327432d);

    /* renamed from: d, reason: collision with root package name */
    public final Map f379213d;

    public p(Map map) {
        this.f379213d = map;
    }

    public final Map d() {
        Map map = this.f379213d;
        if (map.isEmpty()) {
            return q0.f327432d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return linkedHashMap;
        }
        s.e.a(((Map.Entry) it.next()).getValue());
        throw null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p) {
                if (kotlin.jvm.internal.o.b(this.f379213d, ((p) obj).f379213d)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f379213d.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map map = this.f379213d;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            s.e.a(entry.getValue());
            arrayList.add(new oh5.l(str, null));
        }
        return arrayList.iterator();
    }

    public String toString() {
        return "Parameters(map=" + this.f379213d + ')';
    }
}
