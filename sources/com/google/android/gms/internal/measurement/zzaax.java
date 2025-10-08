package com.google.android.gms.internal.measurement;

import com.google.protobuf.f5;
import com.google.protobuf.za;

/* loaded from: classes11.dex */
final class zzaax {
    private static final Class<?> zzbtt = zzuh();
    private static final zzabj<?, ?> zzbtu = zzu(false);
    private static final zzabj<?, ?> zzbtv = zzu(true);
    private static final zzabj<?, ?> zzbtw = new zzabl();

    public static void zzh(Class<?> cls) {
        Class<?> cls2;
        if (!zzzq.class.isAssignableFrom(cls) && (cls2 = zzbtt) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    private static zzabj<?, ?> zzu(boolean z16) {
        try {
            Class<?> clsZzui = zzui();
            if (clsZzui == null) {
                return null;
            }
            return (zzabj) clsZzui.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z16));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static zzabj<?, ?> zzue() {
        return zzbtu;
    }

    public static zzabj<?, ?> zzuf() {
        return zzbtv;
    }

    public static zzabj<?, ?> zzug() {
        return zzbtw;
    }

    private static Class<?> zzuh() {
        try {
            int i16 = f5.f26693d;
            return f5.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzui() {
        return za.class;
    }
}
