package com.tencent.mm.vfs;

import java.util.Objects;

/* loaded from: classes10.dex */
public abstract class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f199482a;

    /* renamed from: b, reason: collision with root package name */
    public final int f199483b;

    /* renamed from: c, reason: collision with root package name */
    public final int f199484c;

    /* renamed from: d, reason: collision with root package name */
    public final String f199485d;

    /* renamed from: e, reason: collision with root package name */
    public long f199486e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f199487f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f199488g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f199489h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f199490i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f199491j = 0;

    /* renamed from: k, reason: collision with root package name */
    public boolean f199492k = false;

    public b1(String str, int i16, int i17, String str2) {
        this.f199482a = str;
        this.f199483b = i16;
        this.f199484c = i17;
        this.f199485d = str2;
    }

    public abstract boolean a(a1 a1Var);

    public a1 b() {
        if (this.f199492k) {
            return new a1(this.f199482a, this.f199483b, this.f199484c, this.f199485d, this.f199486e, this.f199487f, this.f199488g, this.f199489h, this.f199490i, this.f199491j, 0L, 0L);
        }
        return null;
    }

    public boolean c(a1 a1Var) {
        if (!a(a1Var)) {
            return false;
        }
        int i16 = this.f199487f;
        if (i16 == 0) {
            this.f199491j = a1Var.f199460j;
        } else {
            this.f199491j = (((this.f199491j * i16) + a1Var.f199460j) + a1Var.f199456f) / (r3 + i16);
        }
        this.f199486e += a1Var.f199455e;
        this.f199487f = i16 + a1Var.f199456f;
        this.f199488g += a1Var.f199457g;
        int i17 = this.f199489h;
        int i18 = a1Var.f199458h;
        if (i18 > i17) {
            this.f199489h = i18;
        }
        long j16 = this.f199490i;
        long j17 = a1Var.f199459i;
        if (j17 > j16) {
            this.f199490i = j17;
        }
        this.f199492k = true;
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Objects.equals(this.f199482a, b1Var.f199482a) && Objects.equals(this.f199485d, b1Var.f199485d) && this.f199483b == b1Var.f199483b && this.f199484c == b1Var.f199484c;
    }

    public int hashCode() {
        return ((this.f199482a.hashCode() ^ this.f199485d.hashCode()) ^ (this.f199483b << 16)) ^ this.f199484c;
    }
}
