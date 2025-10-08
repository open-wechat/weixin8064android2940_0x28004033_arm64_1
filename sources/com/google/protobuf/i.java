package com.google.protobuf;

/* loaded from: classes14.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f26789a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f26790b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f26789a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f26790b = cls2 != null;
    }

    public static boolean a() {
        return (f26789a == null || f26790b) ? false : true;
    }
}
