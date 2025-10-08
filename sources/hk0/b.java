package hk0;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f262330a;

    /* renamed from: b, reason: collision with root package name */
    public final String f262331b;

    /* renamed from: c, reason: collision with root package name */
    public final String f262332c;

    public b(String eggKey, String eggId, String sceneId) {
        o.g(eggKey, "eggKey");
        o.g(eggId, "eggId");
        o.g(sceneId, "sceneId");
        this.f262330a = eggKey;
        this.f262331b = eggId;
        this.f262332c = sceneId;
    }

    @Override // hk0.d
    public Map b() {
        HashMap map = new HashMap();
        map.put("eggKey", this.f262330a);
        map.put("eggId", this.f262331b);
        map.put("sceneId", this.f262332c);
        return map;
    }

    @Override // hk0.d
    public String getName() {
        return "onEasterEggGiftClick";
    }
}
