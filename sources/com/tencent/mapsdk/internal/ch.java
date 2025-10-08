package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.cm;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes11.dex */
public abstract class ch implements cj {

    /* renamed from: a, reason: collision with root package name */
    String f30569a;

    /* renamed from: f, reason: collision with root package name */
    private final Set<a> f30571f = new ConcurrentSkipListSet(new Comparator<a>() { // from class: com.tencent.mapsdk.internal.ch.1
        private static int a(a aVar, a aVar2) {
            return aVar.f30573a.compareTo(aVar2.f30573a);
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(a aVar, a aVar2) {
            return aVar.f30573a.compareTo(aVar2.f30573a);
        }
    });

    /* renamed from: b, reason: collision with root package name */
    public final cs f30570b = new cs();

    public static class a<S extends cn> {

        /* renamed from: a, reason: collision with root package name */
        String f30573a;

        /* renamed from: b, reason: collision with root package name */
        Class<S> f30574b;

        /* renamed from: c, reason: collision with root package name */
        Method f30575c;

        /* renamed from: d, reason: collision with root package name */
        Map<String, String> f30576d;

        /* renamed from: e, reason: collision with root package name */
        S f30577e;

        public a(String str, Class cls, Method method) {
            this.f30573a = str;
            this.f30574b = cls;
            this.f30575c = method;
        }
    }

    private cs c() {
        return this.f30570b;
    }

    private a d(String str) {
        for (a aVar : this.f30571f) {
            if (aVar.f30573a.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    private <S extends cn> S e(Class<S> cls) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Iterator<a> it = this.f30571f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a next = it.next();
            if (next.f30574b == cls) {
                Method method = next.f30575c;
                if (method != null) {
                    try {
                        method.setAccessible(true);
                        Object objInvoke = method.invoke(this, next.f30574b);
                        if (objInvoke != null && objInvoke.getClass() == cls) {
                            S s16 = (S) objInvoke;
                            s16.a(next.f30576d);
                            next.f30577e = s16;
                            return s16;
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                    }
                }
            }
        }
        return (S) b(cls);
    }

    @Override // com.tencent.mapsdk.internal.cj
    public final String a() {
        return this.f30569a;
    }

    public abstract <S extends cn> S b(Class<S> cls);

    public final <S extends cn> S b(String str) {
        a aVarD = d(str);
        if (aVarD == null) {
            return null;
        }
        S s16 = aVarD.f30577e;
        return s16 != null ? s16 : (S) e(aVarD.f30574b);
    }

    private void c(String str) {
        this.f30569a = str;
    }

    @Override // com.tencent.mapsdk.internal.cm
    public final cm.a a(String str) {
        return b(str);
    }

    private a d(Class cls) {
        for (a aVar : this.f30571f) {
            if (aVar.f30574b.equals(cls)) {
                return aVar;
            }
        }
        return null;
    }

    public final void a(cl clVar) throws IllegalAccessException, InstantiationException {
        Iterator<Class<? extends p>> it = clVar.b().iterator();
        while (it.hasNext()) {
            o.a(it.next());
        }
        Map<String, Class<? extends cm.a>> mapA = clVar.a();
        this.f30571f.clear();
        for (Map.Entry<String, Class<? extends cm.a>> entry : mapA.entrySet()) {
            try {
                this.f30571f.add(new a(entry.getKey(), entry.getValue(), ch.class.getDeclaredMethod("b", Class.class)));
            } catch (NoSuchMethodException e16) {
                throw new IllegalStateException(e16);
            }
        }
        Map<String, String> mapA_ = clVar.a_();
        if (mapA_ == null || mapA_.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry2 : mapA_.entrySet()) {
            a(entry2.getKey(), entry2.getValue());
        }
    }

    public final <S extends cn> S c(Class<S> cls) {
        a next;
        Iterator<a> it = this.f30571f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.f30574b.equals(cls)) {
                break;
            }
        }
        if (next != null) {
            S s16 = next.f30577e;
            return s16 != null ? s16 : (S) e(next.f30574b);
        }
        return (S) b(cls);
    }

    @Override // com.tencent.mapsdk.internal.ck
    public final /* bridge */ /* synthetic */ cr b() {
        return this.f30570b;
    }

    private void a(String str, String str2) {
        for (a aVar : this.f30571f) {
            if (aVar.f30576d == null) {
                aVar.f30576d = new HashMap();
            }
            aVar.f30576d.put(str, str2);
            S s16 = aVar.f30577e;
            if (s16 != 0) {
                s16.a(aVar.f30576d);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.cm
    public final <T extends cm.a> void a(String str, Class<T> cls) {
        try {
            this.f30571f.add(new a(str, cls, ch.class.getDeclaredMethod("b", Class.class)));
        } catch (NoSuchMethodException e16) {
            throw new IllegalStateException(e16);
        }
    }

    @Override // com.tencent.mapsdk.internal.cm
    public final <T extends p> void a(Class<T> cls) throws IllegalAccessException, InstantiationException {
        o.a(cls);
    }
}
