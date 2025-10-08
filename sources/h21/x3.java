package h21;

import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes8.dex */
public class x3 implements g4 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f258411b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j4 f258412c;

    public x3(String str, j4 j4Var) {
        this.f258411b = str;
        this.f258412c = j4Var;
    }

    @Override // h21.g4
    public boolean a(Object obj) {
        b5 b5Var = (b5) obj;
        return n4.a(b5Var) || n4.b(b5Var);
    }

    @Override // h21.g4
    public z0 b(String str) {
        j4 j4Var = this.f258412c;
        return j4Var != null ? new z0(str, null, false, j4Var.c(), j4Var.b(), j4Var.a()) : new z0(str, null, false);
    }

    @Override // h21.g4
    public Object d(String str) {
        return h9.Pa().G1(this.f258411b, g4.f258202a);
    }

    @Override // h21.g4
    public String getUsername() {
        return this.f258411b;
    }
}
