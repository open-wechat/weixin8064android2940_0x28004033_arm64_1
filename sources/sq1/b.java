package sq1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a */
    public long f357928a;

    /* renamed from: b */
    public Object f357929b;

    /* renamed from: c */
    public String f357930c;

    /* renamed from: d */
    public final Map f357931d = new HashMap();

    /* renamed from: e */
    public final List f357932e = new ArrayList();

    /* renamed from: f */
    public boolean f357933f;

    public b(a aVar) {
    }

    public c a() {
        return new c(this.f357928a, this.f357929b, this.f357930c, this.f357931d, this.f357932e, this.f357933f, null);
    }

    public b b(Map map) {
        if (map != null && map.size() > 0) {
            ((HashMap) this.f357931d).putAll(map);
        }
        return this;
    }

    public b c(List list) {
        if (list != null && list.size() > 0) {
            ((ArrayList) this.f357932e).addAll(list);
        }
        return this;
    }
}
