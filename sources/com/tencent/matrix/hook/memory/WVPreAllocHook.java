package com.tencent.matrix.hook.memory;

import android.os.Build;
import eh.b;
import vi.j;

/* loaded from: classes11.dex */
public class WVPreAllocHook extends b {

    /* renamed from: b, reason: collision with root package name */
    public static final WVPreAllocHook f34089b = new WVPreAllocHook();

    private native boolean installHooksNative(int i16, ClassLoader classLoader, boolean z16);

    @Override // eh.b
    public String a() {
        return "matrix-memoryhook";
    }

    @Override // eh.b
    public boolean b() {
        return true;
    }

    @Override // eh.b
    public boolean c(boolean z16) {
        j.c("Matrix.WVPreAllocHook", "#onHook, installHooksNative: debug=" + z16, new Object[0]);
        return installHooksNative(Build.VERSION.SDK_INT, getClass().getClassLoader(), z16);
    }
}
