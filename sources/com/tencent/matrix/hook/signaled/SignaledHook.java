package com.tencent.matrix.hook.signaled;

import android.os.Process;
import com.tencent.matrix.hook.jnihook.JniHookJni;
import eh.b;
import f4.a;
import java.lang.reflect.Method;
import jh.a$$a;
import vi.j;

/* loaded from: classes11.dex */
public class SignaledHook extends b {

    /* renamed from: b, reason: collision with root package name */
    public static a f34097b = new a$$a();

    /* renamed from: c, reason: collision with root package name */
    public static final SignaledHook f34098c = new SignaledHook();

    private static native void initLoggerNative(String str);

    private static native void installHooksForJniMethod(Method method);

    private static native void installHooksNative(boolean z16, boolean z17);

    public static void logging(int i16, String str, String str2) {
        if (i16 == 4) {
            j.c(str, str2, new Object[0]);
            return;
        }
        if (i16 == 5) {
            j.f(str, str2, new Object[0]);
            return;
        }
        if (i16 == 6) {
            j.b(str, str2, new Object[0]);
            return;
        }
        throw new IllegalArgumentException("Unknown log level: " + i16 + ", tag=" + str + ", msg=" + str2);
    }

    public static void onSignaled(String str, int i16, int i17, int i18, int i19, int i26) {
        f34097b.accept(new jh.b(str, i16, i17, i18, i19, i26));
    }

    private static native void setIgnoredSoListNative(String[] strArr);

    private static native void setSignalFilterNative(int[] iArr);

    public static native void testKillNative(boolean z16, int[] iArr);

    @Override // eh.b
    public String a() {
        return "matrix-signaledhook";
    }

    @Override // eh.b
    public boolean b() {
        return true;
    }

    @Override // eh.b
    public boolean c(boolean z16) {
        j.c("Matrix.SignaledHook", "#onHook, installHooksNative: debug=" + z16, new Object[0]);
        installHooksNative(false, false);
        return true;
    }

    public void d(String str) {
        initLoggerNative(str);
    }

    public void e(boolean z16, boolean z17) {
        installHooksNative(z16, z17);
    }

    public void f() {
        JniHookJni.c();
        try {
            Class cls = Integer.TYPE;
            installHooksForJniMethod(Process.class.getDeclaredMethod("sendSignal", cls, cls));
        } catch (NoSuchMethodException e16) {
            j.f("Matrix.SignaledHook", "installForJni err:" + e16, new Object[0]);
        }
    }

    public void g(String[] strArr) {
        setIgnoredSoListNative(strArr);
    }

    public void h(int[] iArr) {
        setSignalFilterNative(iArr);
    }
}
