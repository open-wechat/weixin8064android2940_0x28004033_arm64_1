package com.tencent.matrix.hook.jnihook;

import android.util.Log;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import di5.l;
import di5.r;
import fh.a;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import vi.j;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J,\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0007J\t\u0010\r\u001a\u00020\u0003H\u0087 J\u0011\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u0012\u001a\u00020\u0011H\u0087 J\t\u0010\u0014\u001a\u00020\u0013H\u0083 J\u0011\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0083 J\u0011\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0015H\u0083 J\u0011\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0015H\u0083 \u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/matrix/hook/jnihook/JniHookJni;", "", "", "", "signaturePrefixes", "", "onSetHiddenApiExemptions", "([Ljava/lang/String;)I", "bufID", DownloadInfo.PRIORITY, "tag", "msg", "on_println_native", "readPackageNameNative", "mode", "", "getPageSize", "", "setHiddenApiExemptionsEnabled", "Loh5/f0;", "jniPlaceHolder", "Ljava/lang/reflect/Method;", "jniMethodPlaceHolder", "initJniHookByPlaceHolderMethod", "jniMethodSetHiddenApiExemptions", "installHooksForHiddenApiExemptions", "jniMethod_println_native", "installHooksPrintlnNative", "matrix-hooks_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final class JniHookJni {

    /* renamed from: a */
    public static volatile boolean f34053a;

    /* renamed from: b */
    public static l f34054b;

    /* renamed from: c */
    public static r f34055c;

    /* renamed from: e */
    public static final JniHookJni f34057e = new JniHookJni();

    /* renamed from: d */
    public static final g f34056d = h.a(a.f229222d);

    public static final void c() {
        if (!f(false, 1, null)) {
            throw new RuntimeException("Check #isSupported() before calling!");
        }
    }

    public static final int d(r rVar) throws NoSuchMethodException, SecurityException {
        c();
        try {
            f34055c = rVar;
            Class cls = Integer.TYPE;
            Method jniMethod = Log.class.getDeclaredMethod("println_native", cls, cls, String.class, String.class);
            o.f(jniMethod, "jniMethod");
            return installHooksPrintlnNative(jniMethod);
        } catch (Exception e16) {
            j.f("Matrix.JniHookJni", "hookJniMethod_println_native err:" + e16, new Object[0]);
            return -1;
        }
    }

    public static final int e(l lVar) throws NoSuchMethodException, SecurityException {
        c();
        try {
            f34054b = lVar;
            Method jniMethod = Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("setHiddenApiExemptions", String[].class);
            o.f(jniMethod, "jniMethod");
            return installHooksForHiddenApiExemptions(jniMethod);
        } catch (Exception e16) {
            j.f("Matrix.JniHookJni", "hookJniSetHiddenApiExemptions err:" + e16, new Object[0]);
            return -1;
        }
    }

    public static boolean f(boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if (z16) {
            j.c("Matrix.JniHookJni", "init=" + f34053a + ", status=" + ((Number) ((n) f34056d).getValue()).intValue(), new Object[0]);
        }
        return f34053a && ((Number) ((n) f34056d).getValue()).intValue() > 0;
    }

    public static final native long getPageSize(int mode);

    public static final native int initJniHookByPlaceHolderMethod(Method jniMethodPlaceHolder);

    private static final native int installHooksForHiddenApiExemptions(Method jniMethodSetHiddenApiExemptions);

    private static final native int installHooksPrintlnNative(Method jniMethod_println_native);

    public static final native void jniPlaceHolder();

    public static final int onSetHiddenApiExemptions(String[] signaturePrefixes) {
        Integer num;
        j.c("Matrix.JniHookJni", "onSetHiddenApiExemptions: " + signaturePrefixes, new Object[0]);
        l lVar = f34054b;
        if (lVar == null || (num = (Integer) lVar.invoke(signaturePrefixes)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static final int on_println_native(int bufID, int i16, String tag, String msg) {
        Integer num;
        r rVar = f34055c;
        if (rVar == null || (num = (Integer) rVar.E(Integer.valueOf(bufID), Integer.valueOf(i16), tag, msg)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static final native String readPackageNameNative();

    public static final native boolean setHiddenApiExemptionsEnabled();
}
