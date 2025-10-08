package cj5;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public abstract class b {

    /* renamed from: c */
    public static final Map f24242c;

    /* renamed from: a */
    public final k0 f24243a;

    /* renamed from: b */
    public final ConcurrentHashMap f24244b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (c cVar : c.values()) {
            String str = cVar.f24256d;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, cVar);
            }
        }
        f24242c = linkedHashMap;
    }

    public b(k0 javaTypeEnhancementState) {
        kotlin.jvm.internal.o.g(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f24243a = javaTypeEnhancementState;
        this.f24244b = new ConcurrentHashMap();
    }

    public abstract Iterable a(Object obj, boolean z16);

    /* JADX WARN: Removed duplicated region for block: B:163:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final cj5.l0 b(cj5.l0 r18, java.lang.Iterable r19) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj5.b.b(cj5.l0, java.lang.Iterable):cj5.l0");
    }

    public final kj5.o c(Object obj, di5.l lVar) {
        kj5.o oVarH;
        kj5.o oVarH2 = h(obj, ((Boolean) lVar.invoke(obj)).booleanValue());
        if (oVarH2 != null) {
            return oVarH2;
        }
        Object objJ = j(obj);
        if (objJ == null) {
            return null;
        }
        w0 w0VarI = i(obj);
        if (w0VarI == null) {
            w0VarI = this.f24243a.f24310a.f24317a;
        }
        w0VarI.getClass();
        if ((w0VarI == w0.f24369e) || (oVarH = h(objJ, ((Boolean) lVar.invoke(objJ)).booleanValue())) == null) {
            return null;
        }
        return kj5.o.a(oVarH, null, w0VarI == w0.f24370f, 1, null);
    }

    public final Object d(Object obj, sj5.c cVar) {
        for (Object obj2 : f(obj)) {
            if (kotlin.jvm.internal.o.b(e(obj2), cVar)) {
                return obj2;
            }
        }
        return null;
    }

    public abstract sj5.c e(Object obj);

    public abstract Iterable f(Object obj);

    public final boolean g(Object obj, sj5.c cVar) {
        Iterable iterableF = f(obj);
        if ((iterableF instanceof Collection) && ((Collection) iterableF).isEmpty()) {
            return false;
        }
        Iterator it = iterableF.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(e(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0087, code lost:
    
        if (r7.equals("ALWAYS") != false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x009c, code lost:
    
        if (r7.equals("NEVER") == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00a5, code lost:
    
        if (r7.equals("MAYBE") == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x00a8, code lost:
    
        r7 = kj5.n.f290764e;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kj5.o h(java.lang.Object r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj5.b.h(java.lang.Object, boolean):kj5.o");
    }

    public final w0 i(Object obj) {
        String str;
        k0 k0Var = this.f24243a;
        w0 w0Var = (w0) k0Var.f24310a.f24319c.get(e(obj));
        if (w0Var != null) {
            return w0Var;
        }
        Object objD = d(obj, d.f24260d);
        if (objD == null || (str = (String) ph5.n0.W(a(objD, false))) == null) {
            return null;
        }
        w0 w0Var2 = k0Var.f24310a.f24318b;
        if (w0Var2 != null) {
            return w0Var2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return w0.f24369e;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return w0.f24371g;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return w0.f24370f;
        }
        return null;
    }

    public final Object j(Object annotation) {
        Object objJ;
        kotlin.jvm.internal.o.g(annotation, "annotation");
        if (this.f24243a.f24310a.f24320d) {
            return null;
        }
        if (ph5.n0.M(d.f24263g, e(annotation)) || g(annotation, d.f24258b)) {
            return annotation;
        }
        if (!g(annotation, d.f24257a)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f24244b;
        ti5.g gVarD = ak5.f.d((ui5.c) annotation);
        kotlin.jvm.internal.o.d(gVarD);
        Object obj = concurrentHashMap.get(gVarD);
        if (obj != null) {
            return obj;
        }
        Iterator it = f(annotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                objJ = null;
                break;
            }
            objJ = j(it.next());
            if (objJ != null) {
                break;
            }
        }
        if (objJ == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(gVarD, objJ);
        return objPutIfAbsent == null ? objJ : objPutIfAbsent;
    }
}
