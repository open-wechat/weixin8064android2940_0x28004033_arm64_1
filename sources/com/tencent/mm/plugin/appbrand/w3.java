package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class w3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ n4 f85684a;

    /* renamed from: b */
    public final /* synthetic */ h3 f85685b;

    public w3(h3 h3Var, n4 n4Var) {
        this.f85685b = h3Var;
        this.f85684a = n4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = (com.tencent.mm.plugin.appbrand.page.h7) obj;
        if (h7Var != null) {
            return h7Var;
        }
        if (!this.f85685b.f73819d) {
            v3 v3Var = new v3(this, e65.u.c());
            if (this.f85684a == n4.X_CONFIG) {
                this.f85685b.f73817b.g1(v3Var);
            } else {
                this.f85685b.f73817b.f70478r.a(v3Var);
            }
        }
        return null;
    }
}
