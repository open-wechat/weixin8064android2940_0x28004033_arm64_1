package nn0;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: c, reason: collision with root package name */
    public static volatile g f312821c;

    /* renamed from: d, reason: collision with root package name */
    public static final on0.a f312822d;

    /* renamed from: a, reason: collision with root package name */
    public f f312823a = null;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f312824b = new ConcurrentHashMap();

    static {
        on0.a aVar = on0.a.f321069c;
        f312822d = aVar;
        g gVarB = b();
        e eVar = new e(aVar);
        gVarB.f312824b.put(aVar.f321071b, eVar);
        if (aVar.equals(aVar)) {
            gVarB.f312823a = eVar;
        }
    }

    public static on0.c a(on0.a aVar) {
        if (aVar == null || aVar.equals("")) {
            return null;
        }
        if (f312822d.equals(aVar)) {
            return ((e) b().f312823a).f312818a;
        }
        b().getClass();
        return ((e) ((f) b().f312824b.get(aVar.f321071b))).f312818a;
    }

    public static g b() {
        if (f312821c == null) {
            synchronized (g.class) {
                if (f312821c == null) {
                    f312821c = new g();
                }
            }
        }
        return f312821c;
    }
}
