package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes14.dex */
public abstract class ib {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f26818a = Logger.getLogger(ib.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final Unsafe f26819b;

    /* renamed from: c, reason: collision with root package name */
    public static final Class f26820c;

    /* renamed from: d, reason: collision with root package name */
    public static final hb f26821d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f26822e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f26823f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f26824g;

    /* renamed from: h, reason: collision with root package name */
    public static final long f26825h;

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f26826i;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.ib.<clinit>():void");
    }

    public static Object a(Class cls) {
        try {
            return f26819b.allocateInstance(cls);
        } catch (InstantiationException e16) {
            throw new IllegalStateException(e16);
        }
    }

    public static int b(Class cls) {
        if (f26823f) {
            return f26821d.a(cls);
        }
        return -1;
    }

    public static int c(Class cls) {
        if (f26823f) {
            return f26821d.b(cls);
        }
        return -1;
    }

    public static Field d() {
        Field declaredField;
        Field declaredField2;
        if (i.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(Class cls) {
        if (!i.a()) {
            return false;
        }
        try {
            Class cls2 = f26820c;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean f(Object obj, long j16) {
        return f26821d.d(obj, j16);
    }

    public static byte g(long j16) {
        return f26821d.e(j16);
    }

    public static byte h(byte[] bArr, long j16) {
        return f26821d.f(bArr, f26824g + j16);
    }

    public static byte i(Object obj, long j16) {
        return (byte) ((m(obj, (-4) & j16) >>> ((int) (((~j16) & 3) << 3))) & 255);
    }

    public static byte j(Object obj, long j16) {
        return (byte) ((m(obj, (-4) & j16) >>> ((int) ((j16 & 3) << 3))) & 255);
    }

    public static double k(Object obj, long j16) {
        return f26821d.g(obj, j16);
    }

    public static float l(Object obj, long j16) {
        return f26821d.h(obj, j16);
    }

    public static int m(Object obj, long j16) {
        return f26821d.i(obj, j16);
    }

    public static long n(Object obj, long j16) {
        return f26821d.j(obj, j16);
    }

    public static Object o(Object obj, long j16) {
        return f26821d.k(obj, j16);
    }

    public static Unsafe p() {
        try {
            return (Unsafe) AccessController.doPrivileged(new db());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static long q(Field field) {
        return f26821d.l(field);
    }

    public static void r(byte[] bArr, long j16, byte b16) {
        f26821d.n(bArr, f26824g + j16, b16);
    }

    public static void s(Object obj, long j16, byte b16) {
        long j17 = (-4) & j16;
        int iM = m(obj, j17);
        int i16 = ((~((int) j16)) & 3) << 3;
        u(obj, j17, ((255 & b16) << i16) | (iM & (~(255 << i16))));
    }

    public static void t(Object obj, long j16, byte b16) {
        long j17 = (-4) & j16;
        int i16 = (((int) j16) & 3) << 3;
        u(obj, j17, ((255 & b16) << i16) | (m(obj, j17) & (~(255 << i16))));
    }

    public static void u(Object obj, long j16, int i16) {
        f26821d.q(obj, j16, i16);
    }

    public static void v(Object obj, long j16, long j17) {
        f26821d.r(obj, j16, j17);
    }

    public static void w(Object obj, long j16, Object obj2) {
        f26821d.s(obj, j16, obj2);
    }
}
