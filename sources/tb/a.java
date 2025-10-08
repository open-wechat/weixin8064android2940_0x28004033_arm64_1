package tb;

import java.util.Map;
import java.util.SortedMap;

/* loaded from: classes11.dex */
public abstract class a extends r {
    @Override // tb.u
    public Map a() {
        Map map = this.f362942f;
        if (map != null) {
            return map;
        }
        Map map2 = this.f362937g;
        Map jVar = map2 instanceof SortedMap ? new j(this, (SortedMap) map2) : new e(this, map2);
        this.f362942f = jVar;
        return jVar;
    }

    @Override // tb.u
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
