package vl1;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f384244a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f384245b;

    static {
        int iNextIndex;
        b0 b0Var = b0.f384214d;
        List listI = ph5.c0.i(new oh5.l(b0Var, d0.f384220d), new oh5.l(b0Var, e0.f384225d), new oh5.l(b0Var, f0.f384226d), new oh5.l(new c0("1", "clicfg_clean_new_filters", "0"), i0.f384242d));
        f384244a = listI;
        ListIterator listIterator = listI.listIterator(listI.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (((Boolean) ((di5.a) ((oh5.l) listIterator.previous()).f319907d).invoke()).booleanValue()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        f384245b = iNextIndex + 1;
    }
}
