package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204436a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204437b;

    /* renamed from: c, reason: collision with root package name */
    public j0 f204438c;

    /* renamed from: d, reason: collision with root package name */
    public j0 f204439d;

    public j(Object obj) {
        this.f204436a = obj;
    }

    public void a() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204437b;
                if (j0Var == null) {
                    j0Var = new j0(this.f204436a, "cancel", new Class[0]);
                    this.f204437b = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public void b() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204438c;
                if (j0Var == null) {
                    j0Var = new j0(this.f204436a, "confirm", new Class[0]);
                    this.f204438c = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }
}
