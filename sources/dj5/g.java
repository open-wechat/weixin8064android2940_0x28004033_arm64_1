package dj5;

import kk5.o0;
import qi5.w;
import ti5.v0;
import wi5.t1;

/* loaded from: classes14.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f212055d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0 module = (v0) obj;
        kotlin.jvm.internal.o.g(module, "module");
        ti5.q qVarB = c.b(f.f212052c, module.h().j(w.f337550u));
        o0 type = qVarB != null ? ((t1) qVarB).getType() : null;
        return type == null ? mk5.m.c(mk5.l.I, new String[0]) : type;
    }
}
