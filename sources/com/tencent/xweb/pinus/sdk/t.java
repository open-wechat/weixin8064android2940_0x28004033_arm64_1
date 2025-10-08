package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class t implements s {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204459a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204460b;

    /* renamed from: c, reason: collision with root package name */
    public j0 f204461c;

    public t(Object obj) {
        this.f204459a = obj;
    }

    public CharSequence a() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204461c;
                if (j0Var == null) {
                    j0Var = new j0(this.f204459a, "getDescription", new Class[0]);
                    this.f204461c = j0Var;
                }
            }
            return (CharSequence) j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public int b() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204460b;
                if (j0Var == null) {
                    j0Var = new j0(this.f204459a, "getErrorCode", new Class[0]);
                    this.f204460b = j0Var;
                }
            }
            return ((Integer) j0Var.b(new Object[0])).intValue();
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }
}
