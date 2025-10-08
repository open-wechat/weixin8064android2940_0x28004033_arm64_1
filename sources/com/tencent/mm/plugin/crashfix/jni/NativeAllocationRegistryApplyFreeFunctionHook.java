package com.tencent.mm.plugin.crashfix.jni;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class NativeAllocationRegistryApplyFreeFunctionHook {

    /* renamed from: a, reason: collision with root package name */
    public static long f91243a;

    /* renamed from: b, reason: collision with root package name */
    public static long f91244b;

    public static native long getTestMethodAddr();

    public static native void hook(Method method, Method method2);

    public static boolean isNeedRelease(long j16, long j17) {
        if (j16 == 0 && j17 == 0) {
            return true;
        }
        if (f91243a == j16 && f91244b == j17) {
            m2.e("NativeAllocationRegistryApplyFreeFunctionHook", "protect succ", null);
            g0.INSTANCE.idkeyStat(1113L, 7L, 1L, false);
            return false;
        }
        f91243a = j16;
        f91244b = j17;
        return true;
    }
}
