package com.tencent.mm.storage;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public abstract class f {

    /* renamed from: b */
    public static r53.k3 f183376b;

    /* renamed from: a */
    public final s53.e0 f183377a;

    public f(s53.e0 e0Var) {
        this.f183377a = e0Var;
    }

    public void a(s53.c0 c0Var) {
        k8 k8Var = (k8) this.f183377a;
        synchronized (k8Var.f183571g) {
            ((LinkedList) k8Var.f183571g).add(c0Var);
        }
        k8Var.Jb(c0Var);
    }

    public boolean b(i8 i8Var, nt0.o9 o9Var) {
        return true;
    }

    public void c(i8 i8Var) {
    }

    public xu4.a0 d() {
        return ((k8) this.f183377a).f183579r;
    }

    public String e(String str) {
        return ((k8) this.f183377a).ya(str);
    }

    public abstract String f(String str);

    public void g(xu4.a0 a0Var, String str) {
        ((k8) this.f183377a).lb(a0Var, str);
    }
}
