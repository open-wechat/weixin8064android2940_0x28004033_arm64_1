package ia1;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class h0 {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f268750b = new AtomicInteger(1);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f268751a = new HashMap();

    public h0(f0 f0Var) {
    }

    public e0 a(String str) {
        HashMap map = this.f268751a;
        if (map.containsKey(str)) {
            return (e0) map.get(str);
        }
        return null;
    }
}
