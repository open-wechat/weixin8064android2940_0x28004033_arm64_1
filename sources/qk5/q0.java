package qk5;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public abstract class q0 {

    /* renamed from: a */
    public final ConcurrentHashMap f337837a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AtomicInteger f337838b = new AtomicInteger(0);

    public final int a(String keyQualifiedName) {
        int iIntValue;
        kotlin.jvm.internal.o.g(keyQualifiedName, "keyQualifiedName");
        ConcurrentHashMap concurrentHashMap = this.f337837a;
        p0 p0Var = new p0(this);
        kotlin.jvm.internal.o.g(concurrentHashMap, "<this>");
        Integer num = (Integer) concurrentHashMap.get(keyQualifiedName);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            Integer num2 = (Integer) concurrentHashMap.get(keyQualifiedName);
            if (num2 == null) {
                Object objInvoke = p0Var.invoke(keyQualifiedName);
                concurrentHashMap.putIfAbsent(keyQualifiedName, Integer.valueOf(((Number) objInvoke).intValue()));
                num2 = (Integer) objInvoke;
            }
            kotlin.jvm.internal.o.d(num2);
            iIntValue = num2.intValue();
        }
        return iIntValue;
    }
}
