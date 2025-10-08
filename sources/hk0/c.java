package hk0;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f262333a;

    /* renamed from: b, reason: collision with root package name */
    public final String f262334b;

    /* renamed from: c, reason: collision with root package name */
    public final String f262335c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f262336d;

    /* renamed from: e, reason: collision with root package name */
    public final String f262337e;

    public c(String eggKey, String eggId, String sceneId, boolean z16, String extString) {
        o.g(eggKey, "eggKey");
        o.g(eggId, "eggId");
        o.g(sceneId, "sceneId");
        o.g(extString, "extString");
        this.f262333a = eggKey;
        this.f262334b = eggId;
        this.f262335c = sceneId;
        this.f262336d = z16;
        this.f262337e = extString;
    }

    @Override // hk0.d
    public Map b() {
        HashMap map = new HashMap();
        map.put("eggKey", this.f262333a);
        map.put("eggId", this.f262334b);
        map.put("sceneId", this.f262335c);
        map.put("animationType", Integer.valueOf(this.f262336d ? 2 : 1));
        map.put("extString", this.f262337e);
        return map;
    }

    @Override // hk0.d
    public String getName() {
        return "onEasterEggPlayAnimation";
    }
}
