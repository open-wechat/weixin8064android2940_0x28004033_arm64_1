package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204434a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204435b;

    public h(Object obj) {
        this.f204434a = obj;
    }

    public void a() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204435b;
                if (j0Var == null) {
                    j0Var = new j0(this.f204434a, "cancel", new Class[0]);
                    this.f204435b = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }
}
