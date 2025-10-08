package kk5;

import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes14.dex */
public abstract class z0 extends c3 implements nk5.j, nk5.k {
    public z0() {
        super(null);
    }

    @Override // kk5.c3
    /* renamed from: D0 */
    public abstract z0 A0(boolean z16);

    @Override // kk5.c3
    /* renamed from: E0 */
    public abstract z0 C0(r1 r1Var);

    public String toString() throws IOException {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", vj5.s.r(vj5.s.f383642c, (ui5.c) it.next(), null, 2, null), "] "};
            for (int i16 = 0; i16 < 3; i16++) {
                sb6.append(strArr[i16]);
            }
        }
        sb6.append(w0());
        if (!u0().isEmpty()) {
            ph5.n0.d0(u0(), sb6, ", ", "<", ">", 0, null, null, 112, null);
        }
        if (x0()) {
            sb6.append("?");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
