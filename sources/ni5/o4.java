package ni5;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class o4 {

    /* renamed from: a */
    public static final sj5.c f311735a = new sj5.c("kotlin.jvm.JvmStatic");

    public static final k0 a(Object obj) {
        k0 k0Var = obj instanceof k0 ? (k0) obj : null;
        if (k0Var != null) {
            return k0Var;
        }
        y1 y1VarB = b(obj);
        return y1VarB != null ? y1VarB : c(obj);
    }

    public static final y1 b(Object obj) {
        y1 y1Var = obj instanceof y1 ? (y1) obj : null;
        if (y1Var != null) {
            return y1Var;
        }
        kotlin.jvm.internal.l lVar = obj instanceof kotlin.jvm.internal.l ? (kotlin.jvm.internal.l) obj : null;
        ki5.c cVarCompute = lVar != null ? lVar.compute() : null;
        if (cVarCompute instanceof y1) {
            return (y1) cVarCompute;
        }
        return null;
    }

    public static final q3 c(Object obj) {
        q3 q3Var = obj instanceof q3 ? (q3) obj : null;
        if (q3Var != null) {
            return q3Var;
        }
        kotlin.jvm.internal.b0 b0Var = obj instanceof kotlin.jvm.internal.b0 ? (kotlin.jvm.internal.b0) obj : null;
        ki5.c cVarCompute = b0Var != null ? b0Var.compute() : null;
        if (cVarCompute instanceof q3) {
            return (q3) cVarCompute;
        }
        return null;
    }

    public static final List d(ui5.a aVar) throws IllegalAccessException, IllegalArgumentException, NegativeArraySizeException, InvocationTargetException {
        boolean z16;
        List listC;
        Annotation annotationJ;
        kotlin.jvm.internal.o.g(aVar, "<this>");
        ui5.k<ui5.c> annotations = aVar.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        for (ui5.c cVar : annotations) {
            ti5.x1 source = cVar.getSource();
            if (source instanceof yi5.b) {
                annotationJ = ((yi5.b) source).f437108b;
            } else if (source instanceof yi5.l) {
                zi5.b0 b0Var = ((yi5.l) source).f437120b;
                zi5.j jVar = b0Var instanceof zi5.j ? (zi5.j) b0Var : null;
                annotationJ = jVar != null ? jVar.f445129a : null;
            } else {
                annotationJ = j(cVar);
            }
            if (annotationJ != null) {
                arrayList.add(annotationJ);
            }
        }
        if (arrayList.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(ci5.a.b(ci5.a.a((Annotation) it.next())).getSimpleName(), "Container")) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        if (!z16) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Annotation annotation : arrayList) {
            Class clsB = ci5.a.b(ci5.a.a(annotation));
            if (!kotlin.jvm.internal.o.b(clsB.getSimpleName(), "Container") || clsB.getAnnotation(kotlin.jvm.internal.k0.class) == null) {
                listC = ph5.b0.c(annotation);
            } else {
                Object objInvoke = clsB.getDeclaredMethod("value", new Class[0]).invoke(annotation, new Object[0]);
                kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                listC = ph5.v.f((Annotation[]) objInvoke);
            }
            ph5.h0.u(arrayList2, listC);
        }
        return arrayList2;
    }

    public static final Object e(Type type) {
        kotlin.jvm.internal.o.g(type, "type");
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (kotlin.jvm.internal.o.b(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (kotlin.jvm.internal.o.b(type, Character.TYPE)) {
            return (char) 0;
        }
        if (kotlin.jvm.internal.o.b(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (kotlin.jvm.internal.o.b(type, Short.TYPE)) {
            return (short) 0;
        }
        if (kotlin.jvm.internal.o.b(type, Integer.TYPE)) {
            return 0;
        }
        if (kotlin.jvm.internal.o.b(type, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (kotlin.jvm.internal.o.b(type, Long.TYPE)) {
            return 0L;
        }
        if (kotlin.jvm.internal.o.b(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (kotlin.jvm.internal.o.b(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final ti5.b f(Class moduleAnchor, uj5.h0 proto, pj5.g nameResolver, pj5.k typeTable, pj5.a metadataVersion, di5.p createDescriptor) {
        List list;
        kotlin.jvm.internal.o.g(moduleAnchor, "moduleAnchor");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.o.g(createDescriptor, "createDescriptor");
        yi5.k kVarA = b4.a(moduleAnchor);
        if (proto instanceof nj5.j0) {
            list = ((nj5.j0) proto).f312106o;
        } else {
            if (!(proto instanceof nj5.u0)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((nj5.u0) proto).f312342o;
        }
        List list2 = list;
        gk5.q qVar = kVarA.f437118a;
        ti5.v0 v0Var = qVar.f248009b;
        pj5.l lVar = pj5.m.f327833a;
        pj5.m mVar = pj5.m.f327834b;
        kotlin.jvm.internal.o.d(list2);
        return (ti5.b) createDescriptor.invoke(new gk5.s0(new gk5.t(qVar, nameResolver, v0Var, typeTable, mVar, metadataVersion, null, null, list2)), proto);
    }

    public static final ti5.r1 g(ti5.b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        if (bVar.Y() == null) {
            return null;
        }
        ti5.m mVarE = bVar.e();
        kotlin.jvm.internal.o.e(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((ti5.g) mVarE).O();
    }

    public static final boolean h(ki5.w wVar) {
        kk5.o0 o0Var;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        w3 w3Var = wVar instanceof w3 ? (w3) wVar : null;
        return (w3Var == null || (o0Var = w3Var.f311800d) == null || !wj5.m.g(o0Var)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final Class i(ClassLoader classLoader, sj5.b bVar, int i16) {
        si5.d dVar = si5.d.f356677a;
        sj5.e eVarI = bVar.b().i();
        kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
        sj5.b bVarG = dVar.g(eVarI);
        if (bVarG != null) {
            bVar = bVarG;
        }
        String strB = bVar.h().b();
        kotlin.jvm.internal.o.f(strB, "asString(...)");
        String strB2 = bVar.i().b();
        kotlin.jvm.internal.o.f(strB2, "asString(...)");
        if (kotlin.jvm.internal.o.b(strB, "kotlin")) {
            switch (strB2.hashCode()) {
                case -901856463:
                    if (strB2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (strB2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (strB2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (strB2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (strB2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (strB2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (strB2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (strB2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (strB2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb6 = new StringBuilder();
        if (i16 > 0) {
            for (int i17 = 0; i17 < i16; i17++) {
                sb6.append("[");
            }
            sb6.append("L");
        }
        if (strB.length() > 0) {
            sb6.append(strB.concat("."));
        }
        sb6.append(wk5.i0.s(strB2, '.', '$', false, 4, null));
        if (i16 > 0) {
            sb6.append(";");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return yi5.e.a(classLoader, string);
    }

    public static final Annotation j(ui5.c cVar) throws NegativeArraySizeException {
        ti5.g gVarD = ak5.f.d(cVar);
        Class clsK = gVarD != null ? k(gVarD) : null;
        if (!(clsK instanceof Class)) {
            clsK = null;
        }
        if (clsK == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = cVar.c().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            sj5.g gVar = (sj5.g) entry.getKey();
            yj5.g gVar2 = (yj5.g) entry.getValue();
            ClassLoader classLoader = clsK.getClassLoader();
            kotlin.jvm.internal.o.f(classLoader, "getClassLoader(...)");
            Object objL = l(gVar2, classLoader);
            oh5.l lVar = objL != null ? new oh5.l(gVar.h(), objL) : null;
            if (lVar != null) {
                arrayList.add(lVar);
            }
        }
        Map mapO = ph5.c1.o(arrayList);
        Set setKeySet = mapO.keySet();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it.next(), new Class[0]));
        }
        return (Annotation) oi5.h.a(clsK, mapO, arrayList2);
    }

    public static final Class k(ti5.g gVar) {
        kotlin.jvm.internal.o.g(gVar, "<this>");
        ti5.x1 source = gVar.getSource();
        kotlin.jvm.internal.o.f(source, "getSource(...)");
        if (source instanceof lj5.s0) {
            lj5.q0 q0Var = ((lj5.s0) source).f298478b;
            kotlin.jvm.internal.o.e(q0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((yi5.g) q0Var).f437112a;
        }
        if (source instanceof yi5.l) {
            zi5.b0 b0Var = ((yi5.l) source).f437120b;
            kotlin.jvm.internal.o.e(b0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((zi5.x) b0Var).f445152a;
        }
        sj5.b bVarF = ak5.f.f(gVar);
        if (bVarF == null) {
            return null;
        }
        return i(zi5.i.d(gVar.getClass()), bVarF, 0);
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r7v18, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r7v20, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v22, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v23, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v24, types: [long[]] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object l(yj5.g r6, java.lang.ClassLoader r7) throws java.lang.NegativeArraySizeException {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ni5.o4.l(yj5.g, java.lang.ClassLoader):java.lang.Object");
    }
}
