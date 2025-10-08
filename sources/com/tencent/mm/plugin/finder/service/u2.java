package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.storage.t40;
import dz0.w6;
import nt0.y7;
import nt0.z7;
import pp2.f5;
import pp2.i5;

/* loaded from: classes9.dex */
public final class u2 implements z7 {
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
        String str2;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = str;
        if (com.tencent.mm.storage.d3.O3(str)) {
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            h0Var.f292782d = m4.f118706a.h(str);
            str2 = str;
        } else {
            str2 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GetContactInterceptor", "[getContact] sessionId=" + str2 + " talker=" + ((String) h0Var.f292782d), null);
        if (com.tencent.mm.storage.d3.L3((String) h0Var.f292782d)) {
            ((t1) ((i5) bv4.n0.c(i5.class))).sa((String) h0Var.f292782d, new p2(str, h0Var, y7Var));
            return;
        }
        if (com.tencent.mm.storage.d3.N3((String) h0Var.f292782d)) {
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            ((t1) ((i5) bv4.n0.c(i5.class))).Ia((String) h0Var.f292782d, m4.f118706a.c(str, 3), new r2(str, h0Var, y7Var));
            return;
        }
        if (com.tencent.mm.storage.d3.M3((String) h0Var.f292782d)) {
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            String strC = m4.f118706a.c(str, 2);
            i5 i5Var = (i5) bv4.n0.c(i5.class);
            String str3 = (String) h0Var.f292782d;
            t2 t2Var = new t2(str, h0Var, y7Var);
            t1 t1Var = (t1) i5Var;
            t1Var.getClass();
            if (str3 == null || str3.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.ContactService", "username is null.", null);
                t2Var.a(new b32.s1());
                return;
            }
            if (strC.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.ContactService", "sessionId is null.", null);
                t2Var.a(new b32.s1());
                return;
            }
            b32.s1 s1VarX0 = ((t40) ((oh5.n) t1Var.f118767f).getValue()).x0(str3);
            if (s1VarX0 != null) {
                if (!(s1VarX0.G0().length() == 0) && !t1.Ta(t1Var, s1VarX0, false, 0L, 6, null)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[getFinderMsgAliasContact] local completed! result=" + s1VarX0.O0() + '=' + s1VarX0.G0(), null);
                    t2Var.a(s1VarX0);
                    return;
                }
            }
            if (!t1Var.cb(s1VarX0) || t1.Ta(t1Var, s1VarX0, false, 0L, 6, null)) {
                t1Var.Ca().e(new k1(t2Var));
                return;
            }
            StringBuilder sb6 = new StringBuilder("[getFinderMsgAliasContact] isContactRetryLimited contact=");
            sb6.append(s1VarX0 != null ? s1VarX0.O0() : null);
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ContactService", sb6.toString(), null);
            if (s1VarX0 == null) {
                s1VarX0 = new b32.s1(str3);
            }
            t2Var.a(s1VarX0);
        }
    }
}
