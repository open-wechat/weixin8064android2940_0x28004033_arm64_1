package oi5;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class c implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Class f320098a;

    /* renamed from: b, reason: collision with root package name */
    public final List f320099b;

    /* renamed from: c, reason: collision with root package name */
    public final a f320100c;

    /* renamed from: d, reason: collision with root package name */
    public final List f320101d;

    /* renamed from: e, reason: collision with root package name */
    public final List f320102e;

    /* renamed from: f, reason: collision with root package name */
    public final List f320103f;

    /* renamed from: g, reason: collision with root package name */
    public final List f320104g;

    public c(Class jClass, List parameterNames, a callMode, b origin, List methods) {
        kotlin.jvm.internal.o.g(jClass, "jClass");
        kotlin.jvm.internal.o.g(parameterNames, "parameterNames");
        kotlin.jvm.internal.o.g(callMode, "callMode");
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(methods, "methods");
        this.f320098a = jClass;
        this.f320099b = parameterNames;
        this.f320100c = callMode;
        this.f320101d = methods;
        ArrayList arrayList = new ArrayList(ph5.d0.q(methods, 10));
        Iterator it = methods.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f320102e = arrayList;
        List list = this.f320101d;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            Class<?> returnType = ((Method) it5.next()).getReturnType();
            kotlin.jvm.internal.o.d(returnType);
            List list2 = zi5.i.f445124a;
            Class<?> cls = (Class) zi5.i.f445126c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList2.add(returnType);
        }
        this.f320103f = arrayList2;
        List list3 = this.f320101d;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list3, 10));
        Iterator it6 = list3.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((Method) it6.next()).getDefaultValue());
        }
        this.f320104g = arrayList3;
        if (this.f320100c == a.f320091e && origin == b.f320094d) {
            List list4 = this.f320099b;
            kotlin.jvm.internal.o.g(list4, "<this>");
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(list4, 10));
            Iterator it7 = list4.iterator();
            boolean z16 = false;
            while (true) {
                boolean z17 = true;
                if (!it7.hasNext()) {
                    break;
                }
                Object next = it7.next();
                if (!z16 && kotlin.jvm.internal.o.b(next, "value")) {
                    z16 = true;
                    z17 = false;
                }
                if (z17) {
                    arrayList4.add(next);
                }
            }
            if (!arrayList4.isEmpty()) {
                throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            }
        }
    }

    @Override // oi5.k
    public List a() {
        return this.f320102e;
    }

    @Override // oi5.k
    public /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    @Override // oi5.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object[] r15) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oi5.c.call(java.lang.Object[]):java.lang.Object");
    }

    @Override // oi5.k
    public Type getReturnType() {
        return this.f320098a;
    }

    public /* synthetic */ c(Class cls, List list, a aVar, b bVar, List list2, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 16) != 0) {
            list2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2.add(cls.getDeclaredMethod((String) it.next(), new Class[0]));
            }
        }
        this(cls, list, aVar, bVar, list2);
    }
}
