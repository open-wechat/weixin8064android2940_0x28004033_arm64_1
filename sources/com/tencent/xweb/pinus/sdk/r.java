package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class r implements q {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204456a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204457b;

    /* renamed from: c, reason: collision with root package name */
    public j0 f204458c;

    public r(Object obj) {
        this.f204456a = obj;
    }

    public void a() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204458c;
                if (j0Var == null) {
                    j0Var = new j0(this.f204456a, "cancel", new Class[0]);
                    this.f204458c = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }
}
