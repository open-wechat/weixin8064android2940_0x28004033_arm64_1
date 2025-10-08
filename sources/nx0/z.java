package nx0;

import com.tencent.mm.storage.d3;
import nt0.y7;
import nt0.z7;

/* loaded from: classes7.dex */
public final class z implements z7 {
    @Override // nt0.z7
    public void a(String str, String str2, y7 y7Var) {
        if (str != null) {
            h(str, y7Var);
        }
    }

    @Override // nt0.z7
    public void b(String str, int i16, y7 y7Var) {
        if (str != null) {
            h(str, y7Var);
        }
    }

    @Override // nt0.z7
    public void c() {
    }

    @Override // nt0.z7
    public void d(String str) {
    }

    @Override // nt0.z7
    public void e(String str) {
    }

    @Override // nt0.z7
    public void f(String str, String str2) {
        h(str, null);
    }

    @Override // nt0.z7
    public void g(String str, int i16, String str2) {
    }

    public final void h(String str, y7 y7Var) {
        if ((str == null || str.length() == 0) || !d3.g4(str) || ((mx0.y) bv4.n0.c(mx0.y.class)) == null) {
            return;
        }
        y yVar = new y(str, y7Var);
        mx0.h0 h0Var = new mx0.h0(0, str, null);
        h0Var.f307444d = true;
        g1.a(h0Var, yVar);
    }
}
