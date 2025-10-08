package ia1;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f268752b = new AtomicInteger(1);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f268753a = new HashMap();

    public i(g gVar) {
    }

    public f a(String str) {
        HashMap map = this.f268753a;
        if (map.containsKey(str)) {
            return (f) map.get(str);
        }
        return null;
    }
}
