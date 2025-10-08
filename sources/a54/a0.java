package a54;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;
import nt0.z7;

/* loaded from: classes.dex */
public final class a0 implements z7 {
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
    }

    @Override // nt0.z7
    public void g(String str, int i16, String str2) {
    }

    public final void h(String str, y7 y7Var) {
        m2.j("MicroMsg.TextStatus.TextStatusGetContactInterceptor", "getContact() called with: username = " + str + ", callback = " + y7Var, null);
    }
}
