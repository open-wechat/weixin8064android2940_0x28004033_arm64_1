package d05;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public abstract class a0 {
    public static final Class a(ki5.d dVar) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        z zVar = z.f207384a;
        ConcurrentHashMap concurrentHashMap = z.f207385b;
        String strD = dVar.d();
        kotlin.jvm.internal.o.d(strD);
        Object obj = concurrentHashMap.get(strD);
        Class cls = obj instanceof Class ? (Class) obj : null;
        if (cls != null) {
            return cls;
        }
        throw new RuntimeException(dVar + " never import any instance.");
    }

    public static final Class b(Class cls, Class api) {
        kotlin.jvm.internal.o.g(cls, "<this>");
        kotlin.jvm.internal.o.g(api, "api");
        z zVar = z.f207384a;
        z.f207385b.put(api.getName(), cls);
        String str = "withApi " + api.getName() + " ==> " + cls.getName();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.o.g(obj, "obj");
            m2.j("UICProvider", str, obj);
        }
        return cls;
    }

    public static final Class c(Class cls, Class api) {
        kotlin.jvm.internal.o.g(cls, "<this>");
        kotlin.jvm.internal.o.g(api, "api");
        z zVar = z.f207384a;
        z.f207386c.put(api.getName(), cls);
        String str = "withInstanceApi " + api.getName() + " ==> " + cls.getName();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.o.g(obj, "obj");
            m2.j("UICProvider", str, obj);
        }
        return cls;
    }
}
