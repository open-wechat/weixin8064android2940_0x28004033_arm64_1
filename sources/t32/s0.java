package t32;

import com.tencent.mm.modelimage.n2;
import com.tencent.mm.plugin.finder.service.m4;
import com.tencent.mm.storage.z2;
import dz0.w6;
import pp2.f5;

/* loaded from: classes7.dex */
public final class s0 extends ql1.a implements ql1.n {
    @Override // ql1.l
    public boolean o(dv0.t1 t1Var) {
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        m4 m4Var = m4.f118706a;
        kotlin.jvm.internal.o.d(t1Var);
        String str = t1Var.f216431b;
        return (str != null ? wk5.i0.l(str, "@findermsg", false) : false) || r(t1Var);
    }

    @Override // ql1.a
    public boolean r(dv0.t1 params) {
        kotlin.jvm.internal.o.g(params, "params");
        if (!(params instanceof n2)) {
            return false;
        }
        String str = ((n2) params).f66998o;
        String str2 = z2.f184811a;
        return str != null && str.endsWith("findermsg");
    }

    @Override // ql1.a
    public int t() {
        return 1;
    }

    @Override // ql1.a
    public String u(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        return m4.f118706a.f(sessionId);
    }

    @Override // ql1.a
    public String v(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        return m4.f118706a.h(sessionId);
    }
}
