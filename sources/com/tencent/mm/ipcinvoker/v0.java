package com.tencent.mm.ipcinvoker;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public abstract class v0 {

    /* renamed from: a */
    public static final Map f64408a = new ConcurrentHashMap();

    public static Object a(Class cls, Class cls2) {
        try {
            if (!cls2.isAssignableFrom(cls)) {
                af0.c.a("IPC.ObjectStore", "%s isAssignableFrom %s return false", cls2, cls);
                return null;
            }
            if (!cls.isAnnotationPresent(ve0.b.class)) {
                return ze0.c.c(cls, cls2);
            }
            String name = cls.getName();
            Map map = f64408a;
            com.tencent.mm.ipcinvoker.extension.e eVar = (com.tencent.mm.ipcinvoker.extension.e) ((ConcurrentHashMap) map).get(name);
            if (eVar == null) {
                eVar = new com.tencent.mm.ipcinvoker.extension.e(cls);
                ((ConcurrentHashMap) map).put(name, eVar);
            }
            if (eVar.f64348a == null) {
                synchronized (eVar) {
                    if (eVar.f64348a == null) {
                        eVar.f64348a = ze0.c.b(eVar.f64349b);
                    }
                }
            }
            return eVar.f64348a;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object b(String str, Class cls) throws ClassNotFoundException {
        try {
            Class<?> cls2 = Class.forName(str);
            if (!cls.isAssignableFrom(cls2)) {
                af0.c.a("IPC.ObjectStore", "%s isAssignableFrom %s return false", cls, cls2);
                return null;
            }
            if (!cls2.isAnnotationPresent(ve0.b.class)) {
                return ze0.c.d(str, cls);
            }
            Map map = f64408a;
            com.tencent.mm.ipcinvoker.extension.e eVar = (com.tencent.mm.ipcinvoker.extension.e) ((ConcurrentHashMap) map).get(str);
            if (eVar == null) {
                eVar = new com.tencent.mm.ipcinvoker.extension.e(cls2);
                ((ConcurrentHashMap) map).put(str, eVar);
            }
            if (eVar.f64348a == null) {
                synchronized (eVar) {
                    if (eVar.f64348a == null) {
                        eVar.f64348a = ze0.c.b(eVar.f64349b);
                    }
                }
            }
            return eVar.f64348a;
        } catch (Exception unused) {
            return null;
        }
    }
}
