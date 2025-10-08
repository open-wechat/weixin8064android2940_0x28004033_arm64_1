package ki5;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import ni5.w3;
import ph5.n0;

/* loaded from: classes11.dex */
public abstract class h0 {
    public static final String a(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            vk5.l lVarE = vk5.v.e(type, g0.f290493d);
            StringBuilder sb6 = new StringBuilder();
            Iterator it = lVarE.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException("Sequence is empty.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                next = it.next();
            }
            sb6.append(((Class) next).getName());
            sb6.append(wk5.i0.q("[]", vk5.d0.f(lVarE)));
            name = sb6.toString();
        } else {
            name = cls.getName();
        }
        kotlin.jvm.internal.o.d(name);
        return name;
    }

    public static final Type b(w wVar, boolean z16) {
        w3 w3Var = (w3) wVar;
        e eVarI = w3Var.i();
        if (eVarI instanceof x) {
            return new e0((x) eVarI);
        }
        if (!(eVarI instanceof d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + w3Var);
        }
        d dVar = (d) eVarI;
        Class clsC = z16 ? ci5.a.c(dVar) : ci5.a.b(dVar);
        List listH = w3Var.h();
        if (listH.isEmpty()) {
            return clsC;
        }
        if (!clsC.isArray()) {
            return c(clsC, listH);
        }
        if (clsC.getComponentType().isPrimitive()) {
            return clsC;
        }
        z zVar = (z) n0.z0(listH);
        if (zVar == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + w3Var);
        }
        a0 a0Var = zVar.f290503a;
        int i16 = a0Var == null ? -1 : f0.f290492a[a0Var.ordinal()];
        if (i16 == -1 || i16 == 1) {
            return clsC;
        }
        if (i16 != 2 && i16 != 3) {
            throw new oh5.j();
        }
        w wVar2 = zVar.f290504b;
        kotlin.jvm.internal.o.d(wVar2);
        Type typeB = b(wVar2, false);
        return typeB instanceof Class ? clsC : new a(typeB);
    }

    public static final Type c(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(d((z) it.next()));
            }
            return new d0(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList2.add(d((z) it5.next()));
            }
            return new d0(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeC = c(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(listSubList, 10));
        Iterator it6 = listSubList.iterator();
        while (it6.hasNext()) {
            arrayList3.add(d((z) it6.next()));
        }
        return new d0(cls, typeC, arrayList3);
    }

    public static final Type d(z zVar) {
        a0 a0Var = zVar.f290503a;
        if (a0Var == null) {
            return i0.f290494f;
        }
        w wVar = zVar.f290504b;
        kotlin.jvm.internal.o.d(wVar);
        int iOrdinal = a0Var.ordinal();
        if (iOrdinal == 0) {
            return b(wVar, true);
        }
        if (iOrdinal == 1) {
            return new i0(null, b(wVar, true));
        }
        if (iOrdinal == 2) {
            return new i0(b(wVar, true), null);
        }
        throw new oh5.j();
    }
}
