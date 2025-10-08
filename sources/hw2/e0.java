package hw2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import nt0.v7;
import nt0.w6;
import nt0.x7;
import nt0.y7;
import nt0.z7;

/* loaded from: classes7.dex */
public final class e0 implements z7 {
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
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = str;
        if (d3.T3(str)) {
            h0Var.f292782d = ((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).fa(str);
        }
        m2.j("GameLife.GetContactInterceptor", "[getContact] username=" + str + " talker=" + ((String) h0Var.f292782d), null);
        if (d3.S3((String) h0Var.f292782d)) {
            ((x) ((dw2.y) n0.c(dw2.y.class))).da((String) h0Var.f292782d, new c0(str, h0Var, y7Var));
        } else {
            z7 z7VarA = x7.a();
            if (z7VarA instanceof v7) {
                ((w6) ((v7) z7VarA)).f314517a.a(str, "", new d0(h0Var, y7Var));
            }
        }
    }
}
