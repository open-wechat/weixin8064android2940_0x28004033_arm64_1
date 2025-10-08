package gi4;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.n;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Set f247275a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Map f247276b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public boolean f247277c = true;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f247278d = oh5.h.a(i.f247273d);

    public final void a() {
        this.f247277c = true;
        Map map = this.f247276b;
        Iterator it = ((LinkedHashMap) map).values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).a();
        }
        ((LinkedHashMap) map).clear();
    }

    public final void b(h hVar) {
        Map map = this.f247276b;
        h hVar2 = (h) ((LinkedHashMap) map).get(hVar.c());
        f0 f0Var = null;
        boolean z16 = true;
        if (hVar2 != null) {
            h hVarB = hVar2.b(hVar);
            f0 f0Var2 = f0.f319900a;
            if (hVarB != null) {
                map.put(hVar.c(), hVarB);
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                hVar.a();
                z16 = false;
            }
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            map.put(hVar.c(), hVar);
        }
        if (z16 && this.f247277c) {
            this.f247277c = false;
            ((q3) ((n) this.f247278d).getValue()).post(new j(this));
        }
    }

    public final void c(h item) {
        o.g(item, "item");
        item.toString();
        a();
        item.a();
    }

    public final boolean d(String key, h item) {
        o.g(key, "key");
        o.g(item, "item");
        Set set = this.f247275a;
        if (set.contains(key)) {
            item.toString();
            return false;
        }
        item.toString();
        set.add(key);
        b(item);
        return true;
    }
}
