package h21;

import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes8.dex */
public class y3 implements g4 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z3 f258421b;

    public y3(z3 z3Var) {
        this.f258421b = z3Var;
    }

    @Override // h21.g4
    public boolean a(Object obj) {
        b5 b5Var = (b5) obj;
        return n4.a(b5Var) || n4.b(b5Var);
    }

    @Override // h21.g4
    public z0 b(String str) {
        z3 z3Var = this.f258421b;
        j4 j4Var = z3Var.f258429f;
        return j4Var != null ? new z0(str, null, false, j4Var.c(), z3Var.f258429f.b(), z3Var.f258429f.a()) : new z0(str, null, false);
    }

    @Override // h21.g4
    public Object d(String str) {
        return h9.Pa().G1(str, g4.f258202a);
    }

    @Override // h21.g4
    public String getUsername() {
        return this.f258421b.f258427d;
    }
}
