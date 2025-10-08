package j1;

import java.util.List;

/* loaded from: classes12.dex */
public abstract class e1 {

    /* renamed from: a */
    public static final Object f275590a = new x2("provider");

    /* renamed from: b */
    public static final Object f275591b = new x2("provider");

    /* renamed from: c */
    public static final Object f275592c = new x2("compositionLocalMap");

    /* renamed from: d */
    public static final Object f275593d = new x2("providerValues");

    /* renamed from: e */
    public static final Object f275594e = new x2("providers");

    /* renamed from: f */
    public static final Object f275595f = new x2("reference");

    public static final void a(List list, int i16, int i17) {
        int iD = d(list, i16);
        if (iD < 0) {
            iD = -(iD + 1);
        }
        while (iD < list.size() && ((h2) list.get(iD)).f275625b < i17) {
            list.remove(iD);
        }
    }

    public static final void b(i4 i4Var, List list, int i16) {
        if (i4Var.i(i16)) {
            list.add(i4Var.j(i16));
            return;
        }
        int iH = i16 + 1;
        int iH2 = i16 + i4Var.h(i16);
        while (iH < iH2) {
            b(i4Var, list, iH);
            iH += i4Var.h(iH);
        }
    }

    public static final Void c(String message) {
        kotlin.jvm.internal.o.g(message, "message");
        throw new IllegalStateException(("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + message + "). Please report to Google or use https://goo.gle/compose-feedback").toString());
    }

    public static final int d(List list, int i16) {
        int size = list.size() - 1;
        int i17 = 0;
        while (i17 <= size) {
            int i18 = (i17 + size) >>> 1;
            int i19 = kotlin.jvm.internal.o.i(((h2) list.get(i18)).f275625b, i16);
            if (i19 < 0) {
                i17 = i18 + 1;
            } else {
                if (i19 <= 0) {
                    return i18;
                }
                size = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    public static final void e(n4 n4Var, c4 rememberManager) {
        k3 k3Var;
        j1 j1Var;
        kotlin.jvm.internal.o.g(n4Var, "<this>");
        kotlin.jvm.internal.o.g(rememberManager, "rememberManager");
        int iF = n4Var.f(n4Var.f275733b, n4Var.m(n4Var.f275749r));
        int[] iArr = n4Var.f275733b;
        int i16 = n4Var.f275749r;
        m4 m4Var = new m4(iF, n4Var.f(iArr, n4Var.m(i16 + n4Var.n(i16))), n4Var);
        while (m4Var.hasNext()) {
            Object next = m4Var.next();
            if (next instanceof d4) {
                ((i1) rememberManager).c((d4) next);
            } else if ((next instanceof k3) && (j1Var = (k3Var = (k3) next).f275694a) != null) {
                j1Var.f275669t = true;
                k3Var.f275694a = null;
            }
        }
        n4Var.z();
    }

    public static final void f(boolean z16) {
        if (z16) {
            return;
        }
        c("Check failed".toString());
        throw null;
    }
}
