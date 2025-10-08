package r53;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public abstract class f4 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f342388a = new ConcurrentHashMap();

    public static void a(int i16, g4 g4Var) {
        ConcurrentHashMap concurrentHashMap = f342388a;
        nh5.a.g(null, concurrentHashMap.get(Integer.valueOf(i16)) == null);
        concurrentHashMap.put(Integer.valueOf(i16), g4Var);
    }
}
