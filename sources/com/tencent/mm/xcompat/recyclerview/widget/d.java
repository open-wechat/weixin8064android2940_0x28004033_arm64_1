package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public long f201111a = 0;

    /* renamed from: b, reason: collision with root package name */
    public d f201112b;

    public void a(int i16) {
        if (i16 < 64) {
            this.f201111a &= ~(1 << i16);
            return;
        }
        d dVar = this.f201112b;
        if (dVar != null) {
            dVar.a(i16 - 64);
        }
    }

    public int b(int i16) {
        d dVar = this.f201112b;
        return dVar == null ? i16 >= 64 ? Long.bitCount(this.f201111a) : Long.bitCount(this.f201111a & ((1 << i16) - 1)) : i16 < 64 ? Long.bitCount(this.f201111a & ((1 << i16) - 1)) : dVar.b(i16 - 64) + Long.bitCount(this.f201111a);
    }

    public final void c() {
        if (this.f201112b == null) {
            this.f201112b = new d();
        }
    }

    public boolean d(int i16) {
        if (i16 < 64) {
            return (this.f201111a & (1 << i16)) != 0;
        }
        c();
        return this.f201112b.d(i16 - 64);
    }

    public void e(int i16, boolean z16) {
        if (i16 >= 64) {
            c();
            this.f201112b.e(i16 - 64, z16);
            return;
        }
        long j16 = this.f201111a;
        boolean z17 = (Long.MIN_VALUE & j16) != 0;
        long j17 = (1 << i16) - 1;
        this.f201111a = ((j16 & (~j17)) << 1) | (j16 & j17);
        if (z16) {
            h(i16);
        } else {
            a(i16);
        }
        if (z17 || this.f201112b != null) {
            c();
            this.f201112b.e(0, z17);
        }
    }

    public boolean f(int i16) {
        if (i16 >= 64) {
            c();
            return this.f201112b.f(i16 - 64);
        }
        long j16 = 1 << i16;
        long j17 = this.f201111a;
        boolean z16 = (j17 & j16) != 0;
        long j18 = j17 & (~j16);
        this.f201111a = j18;
        long j19 = j16 - 1;
        this.f201111a = (j18 & j19) | Long.rotateRight((~j19) & j18, 1);
        d dVar = this.f201112b;
        if (dVar != null) {
            if (dVar.d(0)) {
                h(63);
            }
            this.f201112b.f(0);
        }
        return z16;
    }

    public void g() {
        this.f201111a = 0L;
        d dVar = this.f201112b;
        if (dVar != null) {
            dVar.g();
        }
    }

    public void h(int i16) {
        if (i16 < 64) {
            this.f201111a |= 1 << i16;
        } else {
            c();
            this.f201112b.h(i16 - 64);
        }
    }

    public String toString() {
        if (this.f201112b == null) {
            return Long.toBinaryString(this.f201111a);
        }
        return this.f201112b.toString() + "xx" + Long.toBinaryString(this.f201111a);
    }
}
