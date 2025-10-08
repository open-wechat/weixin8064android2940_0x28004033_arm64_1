package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.plugin.appbrand.appusage.a6;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.appusage.z5;

/* loaded from: classes8.dex */
public final class v {

    /* renamed from: a */
    public static final v f86786a = new v();

    /* renamed from: b */
    public static g1 f86787b;

    /* renamed from: c */
    public static h f86788c;

    /* renamed from: d */
    public static m f86789d;

    public final synchronized h a() {
        y5 y5Var;
        if (f86788c == null && (y5Var = (y5) bv4.n0.c(y5.class)) != null) {
            f86788c = new h(y5Var);
        }
        return f86788c;
    }

    public final synchronized m b() {
        if (f86789d == null) {
            z5 z5Var = (z5) bv4.n0.c(z5.class);
            if (z5Var != null) {
                f86789d = new m(z5Var);
            }
        }
        return f86789d;
    }

    public final synchronized g1 c() {
        a6 a6Var;
        if (f86787b == null && (a6Var = (a6) bv4.n0.c(a6.class)) != null) {
            f86787b = new g1(a6Var);
        }
        return f86787b;
    }
}
