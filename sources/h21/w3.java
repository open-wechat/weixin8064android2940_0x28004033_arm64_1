package h21;

import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes8.dex */
public class w3 implements g4 {

    /* renamed from: b */
    public final /* synthetic */ String f258407b;

    /* renamed from: c */
    public final /* synthetic */ j4 f258408c;

    public w3(String str, j4 j4Var) {
        this.f258407b = str;
        this.f258408c = j4Var;
    }

    @Override // h21.g4
    public boolean a(Object obj) {
        b5 b5Var = (b5) obj;
        return n4.a(b5Var) || n4.b(b5Var);
    }

    @Override // h21.g4
    public z0 b(String str) {
        j4 j4Var = this.f258408c;
        return j4Var != null ? new z0(null, str, false, j4Var.c(), j4Var.b(), j4Var.a()) : new z0(null, str, false);
    }

    @Override // h21.g4
    public Object d(String str) {
        return h9.Pa().v1(this.f258407b, g4.f258202a);
    }

    @Override // h21.g4
    public String getUsername() {
        return q3.e(this.f258407b);
    }
}
