package ni5;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public abstract class h {

    /* renamed from: a */
    public static final a f311672a = b.a(f.f311650d);

    /* renamed from: b */
    public static final a f311673b = b.a(g.f311667d);

    static {
        b.a(c.f311630d);
        b.a(e.f311644d);
        b.a(d.f311637d);
    }

    public static final k1 a(Class jClass) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.o.g(jClass, "jClass");
        i iVar = (i) f311672a;
        iVar.getClass();
        ConcurrentHashMap concurrentHashMap = iVar.f311678b;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = iVar.f311677a.invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (k1) objInvoke;
    }
}
