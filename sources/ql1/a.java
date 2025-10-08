package ql1;

import bv4.n0;
import dv0.n1;
import dv0.t1;
import tv.c0;
import uv.i0;

/* loaded from: classes7.dex */
public abstract class a implements l {

    /* renamed from: d */
    public l f337986d;

    @Override // ql1.l
    public n1 b(t1 t1Var) {
        n1 n1VarB = s().b(t1Var);
        kotlin.jvm.internal.o.f(n1VarB, "createEmojiCgi(...)");
        return n1VarB;
    }

    @Override // ql1.l
    public n1 f(t1 t1Var) {
        n1 n1VarF = s().f(t1Var);
        kotlin.jvm.internal.o.f(n1VarF, "createTextCgi(...)");
        return n1VarF;
    }

    @Override // ql1.l
    public n1 l(t1 t1Var) {
        n1 n1VarL = s().l(t1Var);
        kotlin.jvm.internal.o.f(n1VarL, "createCdnImageCgi(...)");
        return n1VarL;
    }

    @Override // ql1.l
    public void n() {
        s().n();
    }

    @Override // ql1.l
    public n1 p(t1 t1Var) {
        n1 n1VarP = s().p(t1Var);
        kotlin.jvm.internal.o.f(n1VarP, "createImageCgi(...)");
        return n1VarP;
    }

    @Override // ql1.l
    public n1 q(t1 t1Var) {
        n1 n1VarQ = s().q(t1Var);
        kotlin.jvm.internal.o.f(n1VarQ, "createVideoCgi(...)");
        return n1VarQ;
    }

    public abstract boolean r(t1 t1Var);

    public final synchronized l s() {
        l lVar;
        if (this.f337986d == null) {
            ((c0) ((i0) n0.c(i0.class))).getClass();
            this.f337986d = new f(this);
        }
        lVar = this.f337986d;
        kotlin.jvm.internal.o.d(lVar);
        return lVar;
    }

    public abstract int t();

    public abstract String u(String str);

    public abstract String v(String str);

    public void w(String str, int i16, int i17, String str2, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
