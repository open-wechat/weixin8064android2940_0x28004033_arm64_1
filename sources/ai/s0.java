package ai;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class s0 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f3597a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f3598b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f3599c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f3600d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public t0 f3601e;

    public s0 a() {
        this.f3601e.f3603b = true;
        return this;
    }

    public s0 b(String str) {
        ci.b.a(str, "mClassName");
        t0 t0Var = new t0("any subclass of ".concat(str));
        this.f3601e = t0Var;
        this.f3600d.put(str, t0Var);
        return this;
    }

    public s0 c(String str, String str2) {
        ci.b.a(str, "mClassName");
        ci.b.a(str2, "fieldName");
        Map map = this.f3597a;
        Map linkedHashMap = (Map) ((LinkedHashMap) map).get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(str, linkedHashMap);
        }
        t0 t0Var = new t0("field " + str + "#" + str2);
        this.f3601e = t0Var;
        linkedHashMap.put(str2, t0Var);
        return this;
    }

    public s0 d(String str, String str2) {
        ci.b.a(str, "mClassName");
        ci.b.a(str2, "fieldName");
        Map map = this.f3598b;
        Map linkedHashMap = (Map) ((LinkedHashMap) map).get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(str, linkedHashMap);
        }
        t0 t0Var = new t0("static field " + str + "#" + str2);
        this.f3601e = t0Var;
        linkedHashMap.put(str2, t0Var);
        return this;
    }
}
