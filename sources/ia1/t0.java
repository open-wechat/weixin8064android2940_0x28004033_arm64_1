package ia1;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class t0 {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f268858b = new AtomicInteger(1);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f268859a = new HashMap();

    public t0(r0 r0Var) {
    }

    public a81.i a(String str) {
        HashMap map = this.f268859a;
        if (map.containsKey(str)) {
            return (a81.i) map.get(str);
        }
        return null;
    }
}
