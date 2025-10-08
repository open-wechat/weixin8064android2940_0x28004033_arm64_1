package uj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.h0;
import nt0.v7;
import nt0.w6;
import nt0.x7;
import nt0.y7;
import nt0.z7;
import rj1.z0;

/* loaded from: classes7.dex */
public final class n implements z7 {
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
        h0 h0Var = new h0();
        h0Var.f292782d = str;
        if (d3.D3(str)) {
            ah0.v.V(new l(y7Var, str, z0.da().x0(str)));
        } else {
            z7 z7VarA = x7.a();
            if (z7VarA instanceof v7) {
                ((w6) ((v7) z7VarA)).f314517a.a(str, "", new m(h0Var, y7Var));
            }
        }
        m2.j("BizFans.BizFansContactInterceptor", "[getContact] username=" + str + ' ', null);
    }
}
