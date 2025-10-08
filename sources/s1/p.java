package s1;

import j1.c2;
import j1.e4;
import j1.h3;
import j1.k3;
import j1.n1;
import j1.y0;
import java.util.LinkedHashMap;
import java.util.Map;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p implements h {

    /* renamed from: d, reason: collision with root package name */
    public static final x f351409d = b0.a(i.f351393d, j.f351394d);

    /* renamed from: a, reason: collision with root package name */
    public final Map f351410a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f351411b;

    /* renamed from: c, reason: collision with root package name */
    public s f351412c;

    public p(Map savedStates) {
        kotlin.jvm.internal.o.g(savedStates, "savedStates");
        this.f351410a = savedStates;
        this.f351411b = new LinkedHashMap();
    }

    public void a(Object key, di5.p content, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(content, "content");
        y0 y0Var = (y0) oVar;
        y0Var.V(-111644091);
        y0Var.U(-1530021272);
        y0Var.W(207, key);
        y0Var.U(1516495192);
        y0Var.U(-3687241);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            s sVar = this.f351412c;
            if (!(sVar == null ? true : sVar.b(key))) {
                throw new IllegalArgumentException(("Type of the key " + key + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
            }
            objY = new l(this, key);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        l lVar = (l) objY;
        n1.a(new h3[]{w.f351421a.b(lVar.f351398c)}, content, y0Var, (i16 & 112) | 8);
        c2.a(f0.f319900a, new n(this, key, lVar), y0Var, 0);
        y0Var.o(false);
        if (y0Var.f275881y && y0Var.E.f275650h == y0Var.f275882z) {
            y0Var.f275882z = -1;
            y0Var.f275881y = false;
        }
        y0Var.o(false);
        y0Var.o(false);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new o(this, key, content, i16);
    }
}
