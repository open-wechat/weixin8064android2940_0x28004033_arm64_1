package sq1;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f357934a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f357935b;

    /* renamed from: c, reason: collision with root package name */
    public final String f357936c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f357937d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final List f357938e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f357939f;

    public c(long j16, Object obj, String str, Map map, List list, boolean z16, a aVar) {
        this.f357934a = j16;
        this.f357935b = obj;
        this.f357936c = str;
        if (map != null) {
            for (String str2 : map.keySet()) {
                Object obj2 = map.get(str2);
                if (obj2 != null) {
                    ((ConcurrentHashMap) this.f357937d).put(str2, obj2);
                }
            }
        }
        this.f357938e = list;
        this.f357939f = z16;
    }

    public static b a() {
        return new b(null);
    }

    public String toString() {
        return "EventData{mTarget=" + this.f357935b + ", mTime='" + this.f357934a + "', mEventId='" + this.f357936c + "', mRouteRules='" + this.f357938e + "', mIsBringPageInfo='" + this.f357939f + "', mParams=" + this.f357937d + '}';
    }
}
