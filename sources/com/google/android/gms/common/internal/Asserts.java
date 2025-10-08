package com.google.android.gms.common.internal;

import android.os.Looper;

/* loaded from: classes11.dex */
public final class Asserts {
    private Asserts() {
        throw new AssertionError("Uninstantiable");
    }

    public static void checkMainThread(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        new StringBuilder(String.valueOf(Thread.currentThread()).length() + 57 + String.valueOf(Looper.getMainLooper().getThread()).length());
        throw new IllegalStateException(str);
    }

    public static void checkNotMainThread(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return;
        }
        new StringBuilder(String.valueOf(Thread.currentThread()).length() + 56 + String.valueOf(Looper.getMainLooper().getThread()).length());
        throw new IllegalStateException(str);
    }

    public static void checkNotNull(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("null reference");
        }
    }

    public static void checkNull(Object obj) {
        if (obj != null) {
            throw new IllegalArgumentException("non-null reference");
        }
    }

    public static void checkState(boolean z16) {
        if (!z16) {
            throw new IllegalStateException();
        }
    }

    public static void fail(Object obj) {
        throw new IllegalStateException(String.valueOf(obj));
    }

    public static void checkNotNull(Object obj, Object obj2) {
        if (obj == null) {
            throw new IllegalArgumentException(String.valueOf(obj2));
        }
    }

    public static void checkState(boolean z16, Object obj) {
        if (!z16) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkState(boolean z16, String str, Object... objArr) {
        if (!z16) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
