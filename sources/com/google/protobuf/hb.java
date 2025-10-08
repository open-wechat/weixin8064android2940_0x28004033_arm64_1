package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes14.dex */
public abstract class hb {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f26788a;

    public hb(Unsafe unsafe) {
        this.f26788a = unsafe;
    }

    public final int a(Class cls) {
        return this.f26788a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f26788a.arrayIndexScale(cls);
    }

    public abstract void c(long j16, byte[] bArr, long j17, long j18);

    public abstract boolean d(Object obj, long j16);

    public abstract byte e(long j16);

    public abstract byte f(Object obj, long j16);

    public abstract double g(Object obj, long j16);

    public abstract float h(Object obj, long j16);

    public final int i(Object obj, long j16) {
        return this.f26788a.getInt(obj, j16);
    }

    public final long j(Object obj, long j16) {
        return this.f26788a.getLong(obj, j16);
    }

    public final Object k(Object obj, long j16) {
        return this.f26788a.getObject(obj, j16);
    }

    public final long l(Field field) {
        return this.f26788a.objectFieldOffset(field);
    }

    public abstract void m(Object obj, long j16, boolean z16);

    public abstract void n(Object obj, long j16, byte b16);

    public abstract void o(Object obj, long j16, double d16);

    public abstract void p(Object obj, long j16, float f16);

    public final void q(Object obj, long j16, int i16) {
        this.f26788a.putInt(obj, j16, i16);
    }

    public final void r(Object obj, long j16, long j17) {
        this.f26788a.putLong(obj, j16, j17);
    }

    public final void s(Object obj, long j16, Object obj2) {
        this.f26788a.putObject(obj, j16, obj2);
    }
}
