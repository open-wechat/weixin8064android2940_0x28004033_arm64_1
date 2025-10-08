package bd0;

import java.util.HashMap;

/* loaded from: classes12.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a1 f14206a = new a1();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f14207b = new HashMap();

    public final void a(String key, p1 p1Var) {
        kotlin.jvm.internal.o.g(key, "key");
        HashMap map = f14207b;
        if (p1Var == null) {
            map.remove(key);
        } else {
            map.put(key, p1Var);
        }
    }
}
