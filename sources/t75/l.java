package t75;

import androidx.lifecycle.j1;
import in.h0;
import in.o0;
import java.util.HashSet;
import ug0.o;

@cv4.b
/* loaded from: classes7.dex */
public final class l extends o implements k {
    public sz4.i Ca() {
        if (!ug0.g.class.isAssignableFrom(h0.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(h0.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (sz4.i) ((ug0.g) objA);
    }

    public ax0.k Fa() {
        if (!ug0.g.class.isAssignableFrom(a.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(a.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (ax0.k) ((ug0.g) objA);
    }

    public sz4.j Ia() {
        if (!ug0.g.class.isAssignableFrom(o0.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(o0.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (sz4.j) ((ug0.g) objA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public yw0.n Ka(org.w3c.dom.Node r11, t75.j r12) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t75.l.Ka(org.w3c.dom.Node, t75.j):yw0.n");
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(a.class);
        set.add(h0.class);
    }
}
