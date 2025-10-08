package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f199917a;

    /* renamed from: b, reason: collision with root package name */
    public final String f199918b;

    /* renamed from: c, reason: collision with root package name */
    public final long f199919c;

    /* renamed from: d, reason: collision with root package name */
    public final long f199920d;

    /* renamed from: e, reason: collision with root package name */
    public final long f199921e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f199922f;

    /* renamed from: g, reason: collision with root package name */
    public final q2 f199923g;

    public x1(q2 q2Var, String str, String str2, long j16, long j17, long j18, boolean z16) {
        this.f199923g = q2Var;
        this.f199917a = str;
        this.f199918b = str2;
        this.f199919c = j16;
        this.f199920d = j17;
        this.f199921e = j18;
        this.f199922f = z16;
    }

    public boolean a() {
        return b(true);
    }

    public boolean b(boolean z16) {
        boolean z17 = this.f199922f;
        String str = this.f199917a;
        q2 q2Var = this.f199923g;
        return z17 ? q2Var.d(str, z16) : q2Var.e(str);
    }

    public boolean c() {
        return this instanceof k5;
    }

    public Iterable d() {
        if (this.f199922f) {
            return this.f199923g.list(this.f199917a);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(128);
        if (this.f199922f) {
            sb6.append("[DIR] ");
        }
        sb6.append(this.f199917a);
        sb6.append(" -> ");
        sb6.append(this.f199923g);
        return sb6.toString();
    }
}
