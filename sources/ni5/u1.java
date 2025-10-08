package ni5;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class u1 implements kotlin.jvm.internal.f {

    /* renamed from: d */
    public static final wk5.t f311776d = new wk5.t("<v#(\\d+)>");

    public final void i(List list, String str, boolean z16) {
        list.addAll(q(str));
        int size = ((((ArrayList) r5).size() + 32) - 1) / 32;
        for (int i16 = 0; i16 < size; i16++) {
            Class TYPE = Integer.TYPE;
            kotlin.jvm.internal.o.f(TYPE, "TYPE");
            list.add(TYPE);
        }
        if (!z16) {
            list.add(Object.class);
        } else {
            list.remove(kotlin.jvm.internal.i.class);
            list.add(kotlin.jvm.internal.i.class);
        }
    }

    public final Method j(String name, String desc) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method methodR;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(desc, "desc");
        if (kotlin.jvm.internal.o.b(name, "<init>")) {
            return null;
        }
        Class[] clsArr = (Class[]) ((ArrayList) q(desc)).toArray(new Class[0]);
        Class clsS = s(desc, wk5.n0.H(desc, ')', 0, false, 6, null) + 1, desc.length());
        Method methodR2 = r(o(), name, clsArr, clsS, false);
        if (methodR2 != null) {
            return methodR2;
        }
        if (!o().isInterface() || (methodR = r(Object.class, name, clsArr, clsS, false)) == null) {
            return null;
        }
        return methodR;
    }

    public abstract Collection k();

    public abstract Collection l(sj5.g gVar);

    public abstract ti5.o1 m(int i16);

    /* JADX WARN: Removed duplicated region for block: B:54:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Collection n(dk5.s r9, ni5.p1 r10) {
        /*
            r8 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "belonginess"
            kotlin.jvm.internal.o.g(r10, r0)
            ni5.t1 r0 = new ni5.t1
            r0.<init>(r8)
            r1 = 0
            r2 = 3
            java.util.Collection r9 = dk5.v.a(r9, r1, r1, r2, r1)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L20:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L6c
            java.lang.Object r3 = r9.next()
            ti5.m r3 = (ti5.m) r3
            boolean r4 = r3 instanceof ti5.d
            if (r4 == 0) goto L65
            r4 = r3
            ti5.d r4 = (ti5.d) r4
            ti5.g0 r5 = r4.getVisibility()
            ti5.g0 r6 = ti5.f0.f364872h
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
            if (r5 != 0) goto L65
            ti5.c r4 = r4.j()
            r4.getClass()
            ti5.c r5 = ti5.c.FAKE_OVERRIDE
            r6 = 1
            r7 = 0
            if (r4 == r5) goto L4e
            r4 = r6
            goto L4f
        L4e:
            r4 = r7
        L4f:
            ni5.p1 r5 = ni5.p1.f311738d
            if (r10 != r5) goto L55
            r5 = r6
            goto L56
        L55:
            r5 = r7
        L56:
            if (r4 != r5) goto L59
            goto L5a
        L59:
            r6 = r7
        L5a:
            if (r6 == 0) goto L65
            oh5.f0 r4 = oh5.f0.f319900a
            java.lang.Object r3 = r3.D(r0, r4)
            ni5.k0 r3 = (ni5.k0) r3
            goto L66
        L65:
            r3 = r1
        L66:
            if (r3 == 0) goto L20
            r2.add(r3)
            goto L20
        L6c:
            java.util.List r9 = ph5.n0.Q0(r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ni5.u1.n(dk5.s, ni5.p1):java.util.Collection");
    }

    public Class o() {
        Class clsF = f();
        List list = zi5.i.f445124a;
        kotlin.jvm.internal.o.g(clsF, "<this>");
        Class cls = (Class) zi5.i.f445126c.get(clsF);
        return cls == null ? f() : cls;
    }

    public abstract Collection p(sj5.g gVar);

    public final List q(String str) {
        int iH;
        ArrayList arrayList = new ArrayList();
        int i16 = 1;
        while (str.charAt(i16) != ')') {
            int i17 = i16;
            while (str.charAt(i17) == '[') {
                i17++;
            }
            char cCharAt = str.charAt(i17);
            if (wk5.n0.z("VZCBSIFJD", cCharAt, false, 2, null)) {
                iH = i17 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new a4("Unknown type prefix in the method signature: ".concat(str));
                }
                iH = wk5.n0.H(str, ';', i16, false, 4, null) + 1;
            }
            arrayList.add(s(str, i16, iH));
            i16 = iH;
        }
        return arrayList;
    }

    public final Method r(Class cls, String str, Class[] clsArr, Class cls2, boolean z16) throws NoSuchMethodException, SecurityException {
        Class clsA;
        Method methodR;
        if (z16) {
            clsArr[0] = cls;
        }
        Method methodT = t(cls, str, clsArr, cls2);
        if (methodT != null) {
            return methodT;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodR = r(superclass, str, clsArr, cls2, z16)) != null) {
            return methodR;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.o.f(interfaces, "getInterfaces(...)");
        for (Class<?> cls3 : interfaces) {
            kotlin.jvm.internal.o.d(cls3);
            Method methodR2 = r(cls3, str, clsArr, cls2, z16);
            if (methodR2 != null) {
                return methodR2;
            }
            if (z16 && (clsA = yi5.e.a(zi5.i.d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodT2 = t(clsA, str, clsArr, cls2);
                if (methodT2 != null) {
                    return methodT2;
                }
            }
        }
        return null;
    }

    public final Class s(String str, int i16, int i17) throws ClassNotFoundException {
        char cCharAt = str.charAt(i16);
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = zi5.i.d(f());
            String strSubstring = str.substring(i16 + 1, i17 - 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderD.loadClass(wk5.i0.s(strSubstring, '/', '.', false, 4, null));
            kotlin.jvm.internal.o.f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            Class clsS = s(str, i16 + 1, i17);
            sj5.c cVar = o4.f311735a;
            kotlin.jvm.internal.o.g(clsS, "<this>");
            return Array.newInstance((Class<?>) clsS, 0).getClass();
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            kotlin.jvm.internal.o.f(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new a4("Unknown type prefix in the method signature: ".concat(str));
    }

    public final Method t(Class cls, String str, Class[] clsArr, Class cls2) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.o.b(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.o.b(method.getName(), str) && kotlin.jvm.internal.o.b(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
