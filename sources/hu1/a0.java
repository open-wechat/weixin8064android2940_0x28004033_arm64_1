package hu1;

import vj.n7;
import wq4.xf0;

/* loaded from: classes10.dex */
public final class a0 extends n7 implements s {

    /* renamed from: o */
    public final String f265192o;

    /* renamed from: p */
    public final xf0 f265193p;

    /* renamed from: q */
    public final pt1.i f265194q;

    public a0(String productId, xf0 xf0Var, pt1.i iVar) {
        kotlin.jvm.internal.o.g(productId, "productId");
        this.f265192o = productId;
        this.f265193p = xf0Var;
        this.f265194q = iVar;
    }

    @Override // hu1.s
    public boolean a() {
        return this.f383228k;
    }

    @Override // hu1.s
    public p b() {
        return new b0();
    }

    @Override // hu1.s
    public boolean isValid() {
        xf0 xf0VarA;
        String str = this.f265192o;
        if (str.length() == 0) {
            return false;
        }
        pt1.i iVar = this.f265194q;
        if (iVar != null) {
            if (iVar != null && (xf0VarA = iVar.a(true)) != null) {
                str = xf0VarA.f414252d;
            }
            return kotlin.jvm.internal.o.b(str, str);
        }
        xf0 xf0Var = this.f265193p;
        if (xf0Var != null) {
            return kotlin.jvm.internal.o.b(str, xf0Var != null ? xf0Var.f414252d : null);
        }
        return true;
    }
}
