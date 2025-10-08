package hg5;

import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f261518a = new HashMap();

    public static synchronized a a(String str) {
        HashMap map;
        map = f261518a;
        if (!map.containsKey(str)) {
            map.put(str, new a(str));
        }
        return (a) map.get(str);
    }
}
