package y1;

import q2.c1;
import q2.r1;
import q2.w1;

/* loaded from: classes12.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final p2.f f428635a = p2.c.a(z.f428700d);

    public static final void a(p pVar) {
        w1 snapshotObserver;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        c1 c1Var = pVar.f428682q;
        if (c1Var == null) {
            return;
        }
        x properties = pVar.f428680o;
        kotlin.jvm.internal.o.g(properties, "<this>");
        y yVar = (y) properties;
        yVar.f428691a = true;
        d0 d0Var = d0.f428640b;
        kotlin.jvm.internal.o.g(d0Var, "<set-?>");
        yVar.f428692b = d0Var;
        yVar.f428693c = d0Var;
        yVar.f428694d = d0Var;
        yVar.f428695e = d0Var;
        yVar.f428696f = d0Var;
        yVar.f428697g = d0Var;
        yVar.f428698h = d0Var;
        yVar.f428699i = d0Var;
        r1 r1Var = c1Var.f332354h.f332488m;
        if (r1Var != null && (snapshotObserver = r1Var.getSnapshotObserver()) != null) {
            int i16 = p.f428671a1;
            snapshotObserver.a(pVar, o.f428670d, new a0(pVar));
        }
        kotlin.jvm.internal.o.g(properties, "properties");
        if (((y) properties).f428691a) {
            k0.a(pVar);
        } else {
            k0.d(pVar);
        }
    }
}
