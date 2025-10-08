package cj5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ti5.g0 f24264a;

    /* renamed from: b, reason: collision with root package name */
    public static final ti5.g0 f24265b;

    /* renamed from: c, reason: collision with root package name */
    public static final ti5.g0 f24266c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f24267d;

    static {
        a0 a0Var = new a0(xi5.a.f424046c);
        f24264a = a0Var;
        b0 b0Var = new b0(xi5.c.f424048c);
        f24265b = b0Var;
        c0 c0Var = new c0(xi5.b.f424047c);
        f24266c = c0Var;
        HashMap map = new HashMap();
        f24267d = map;
        map.put(a0Var.f364905a, a0Var);
        map.put(b0Var.f364905a, b0Var);
        map.put(c0Var.f364905a, c0Var);
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 5 || i16 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 5 || i16 == 6) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i16 == 5 || i16 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i16 == 2 || i16 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i16 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i16 != 5 && i16 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 5 && i16 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(ek5.g gVar, ti5.q qVar, ti5.m mVar) {
        if (qVar == null) {
            a(0);
            throw null;
        }
        if (mVar == null) {
            a(1);
            throw null;
        }
        if (c(wj5.i.w(qVar), mVar)) {
            return true;
        }
        return ti5.f0.f364867c.a(gVar, qVar, mVar, false);
    }

    public static boolean c(ti5.m mVar, ti5.m mVar2) {
        if (mVar == null) {
            a(2);
            throw null;
        }
        if (mVar2 == null) {
            a(3);
            throw null;
        }
        ti5.d1 d1Var = (ti5.d1) wj5.i.j(mVar, ti5.d1.class, false);
        ti5.d1 d1Var2 = (ti5.d1) wj5.i.j(mVar2, ti5.d1.class, false);
        return (d1Var2 == null || d1Var == null || !((wi5.z0) d1Var).f392461h.equals(((wi5.z0) d1Var2).f392461h)) ? false : true;
    }
}
