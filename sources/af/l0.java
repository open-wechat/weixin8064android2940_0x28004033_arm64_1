package af;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class l0 implements q {

    /* renamed from: d, reason: collision with root package name */
    public final Map f2824d = new ConcurrentHashMap();

    @Override // af.q
    public String getName() {
        return "VideoPlayer#Stub";
    }

    @Override // af.q
    public r i(Class cls) {
        r rVar = (r) ((ConcurrentHashMap) this.f2824d).get(cls);
        if (rVar == null || !cls.isInstance(rVar)) {
            return null;
        }
        return rVar;
    }
}
