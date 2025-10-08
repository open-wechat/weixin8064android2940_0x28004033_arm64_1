package ph5;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public abstract class m extends AbstractMap implements Map, ei5.f {
    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new n1.h((n1.f) this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new n1.j((n1.f) this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return ((n1.f) this).f308079i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new n1.l((n1.f) this);
    }
}
