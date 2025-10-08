package nt0;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class x1 {

    /* renamed from: a */
    public static Set f314533a = new HashSet();

    public static String a(com.tencent.mm.storage.d3 d3Var, String str) {
        return b(d3Var, str, com.tencent.mm.storage.d3.E4(str));
    }

    public static String b(com.tencent.mm.storage.d3 d3Var, String str, boolean z16) {
        if (d3Var == null) {
            return str;
        }
        if (z16 && com.tencent.mm.sdk.platformtools.x8.K0(d3Var.S0()) && com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0())) {
            com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
            return (com.tencent.mm.sdk.platformtools.x8.K0(f2VarA.O0(str)) && s1.u(str)) ? s1.k() : com.tencent.mm.contact.l.q3(f2VarA.O0(str));
        }
        if (d3Var.l2() != null && d3Var.l2().length() > 0) {
            return d3Var.l2();
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(d3Var.S0()) || (!com.tencent.mm.storage.d3.B3(str) && !com.tencent.mm.storage.d3.r4(str))) {
            return com.tencent.mm.storage.d3.u4(str) ? " " : str;
        }
        com.tencent.mm.contact.j jVar = com.tencent.mm.contact.l.B2;
        if (jVar != null) {
            return ((com.tencent.mm.app.j7) jVar).a(str);
        }
        return null;
    }

    public static String c(String str) {
        return (str == null || str.length() <= 0) ? "" : a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true), str);
    }

    public static String d(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return c(str);
        }
        String strE = e(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            return strE;
        }
        String strL = s1.l(str, str2);
        return com.tencent.mm.sdk.platformtools.x8.K0(strL) ? c(str) : strL;
    }

    public static String e(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        return (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) ? "" : com.tencent.mm.contact.l.q3(d3VarN.F0());
    }

    public static String f(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            return str;
        }
        if (com.tencent.mm.storage.d3.E4(str) && com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.S0())) {
            String strO0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().O0(str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strO0)) {
                return strO0;
            }
        }
        return (d3VarN.k2() == null || d3VarN.k2().length() <= 0) ? com.tencent.mm.storage.d3.u4(str) ? " " : str : d3VarN.k2();
    }
}
