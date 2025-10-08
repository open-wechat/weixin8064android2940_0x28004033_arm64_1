package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class z implements y {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204492a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204493b;

    /* renamed from: c, reason: collision with root package name */
    public j0 f204494c;

    public z(Object obj) {
        this.f204492a = obj;
    }

    @Override // com.tencent.xweb.pinus.sdk.y
    public void a() {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204494c;
                if (j0Var == null) {
                    j0Var = new j0(this.f204492a, "deleteAllData", new Class[0]);
                    this.f204494c = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.y
    public void b(String str) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.f204493b;
                if (j0Var == null) {
                    j0Var = new j0(this.f204492a, "deleteOrigin", String.class);
                    this.f204493b = j0Var;
                }
            }
            j0Var.b(str);
        } catch (UnsupportedOperationException unused) {
        }
    }
}
