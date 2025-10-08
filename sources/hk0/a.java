package hk0;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f262326a;

    /* renamed from: b, reason: collision with root package name */
    public final String f262327b;

    /* renamed from: c, reason: collision with root package name */
    public final String f262328c;

    /* renamed from: d, reason: collision with root package name */
    public final int f262329d;

    public a(String eggKey, String eggId, String sceneId, int i16) {
        o.g(eggKey, "eggKey");
        o.g(eggId, "eggId");
        o.g(sceneId, "sceneId");
        this.f262326a = eggKey;
        this.f262327b = eggId;
        this.f262328c = sceneId;
        this.f262329d = i16;
    }

    @Override // hk0.d
    public Map b() {
        HashMap map = new HashMap();
        map.put("eggKey", this.f262326a);
        map.put("eggId", this.f262327b);
        map.put("sceneId", this.f262328c);
        map.put("stopReason", Integer.valueOf(this.f262329d));
        return map;
    }

    @Override // hk0.d
    public String getName() {
        return "onEasterEggForceStop";
    }
}
