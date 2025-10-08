package g1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class m1 {
    public static final float a(w2.k1 k1Var, int i16, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(k1Var, "<this>");
        boolean z18 = k1Var.a(((!z16 || z17) && (z16 || !z17)) ? Math.max(i16 + (-1), 0) : i16) == k1Var.m(i16);
        w2.g gVar = k1Var.f388563b;
        gVar.c(i16);
        int length = gVar.f388511a.f388545a.length();
        List list = gVar.f388518h;
        w2.m mVar = (w2.m) ((ArrayList) list).get(i16 == length ? ph5.c0.h(list) : w2.k.a(list, i16));
        return ((e3.c) mVar.f388570a).c(mVar.b(i16), z18);
    }
}
