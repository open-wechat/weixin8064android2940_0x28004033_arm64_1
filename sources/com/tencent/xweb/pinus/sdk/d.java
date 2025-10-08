package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204366a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204367b;

    /* renamed from: c, reason: collision with root package name */
    public j0 f204368c;

    /* renamed from: d, reason: collision with root package name */
    public j0 f204369d;

    /* renamed from: e, reason: collision with root package name */
    public j0 f204370e;

    /* renamed from: f, reason: collision with root package name */
    public j0 f204371f;

    /* renamed from: g, reason: collision with root package name */
    public j0 f204372g;

    public d(Object obj) {
        this.f204366a = obj;
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public String a(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204368c;
                if (j0Var == null) {
                    j0Var = new j0(this.f204366a, "getCookie", String.class);
                    this.f204368c = j0Var;
                }
            }
            return (String) j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void b(String str, String str2) {
        try {
            f().b(str, str2);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void c() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204370e;
                if (j0Var == null) {
                    j0Var = new j0(this.f204366a, "removeSessionCookie", new Class[0]);
                    this.f204370e = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void d(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204371f;
                if (j0Var == null) {
                    j0Var = new j0(this.f204366a, "setAcceptCookie", Boolean.TYPE);
                    this.f204371f = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void e() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204369d;
                if (j0Var == null) {
                    j0Var = new j0(this.f204366a, "removeAllCookie", new Class[0]);
                    this.f204369d = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    public final synchronized j0 f() {
        j0 j0Var;
        j0Var = this.f204372g;
        if (j0Var == null) {
            j0Var = new j0(this.f204366a, "setCookie", String.class, String.class);
            this.f204372g = j0Var;
        }
        return j0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void flush() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204367b;
                if (j0Var == null) {
                    j0Var = new j0(this.f204366a, "flush", new Class[0]);
                    this.f204367b = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }
}
