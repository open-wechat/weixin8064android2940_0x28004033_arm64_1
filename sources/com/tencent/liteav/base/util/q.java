package com.tencent.liteav.base.util;

import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f27993a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f27994b = false;

    /* renamed from: c, reason: collision with root package name */
    private static String f27995c = "";
    private byte _hellAccFlag_;

    public static boolean a() {
        boolean z16;
        synchronized (f27993a) {
            if (!f27994b) {
                "load library txsoundtouch ".concat(String.valueOf(b("txsoundtouch")));
                b(TextUtils.isEmpty("xffmpeg") ? "txffmpeg" : "xffmpeg");
                f27994b = b("liteavsdk");
            }
            z16 = f27994b;
        }
        return z16;
    }

    private static boolean b(String str) {
        try {
            if (!TextUtils.isEmpty(f27995c) ? a(f27995c, str) : false) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/liteav/base/util/q", "b", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/liteav/base/util/q", "b", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            return true;
        } catch (Error e16) {
            e16.toString();
            return false;
        } catch (Exception e17) {
            e17.toString();
            return false;
        }
    }

    private static boolean a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            CsoLoader.g(str + "/lib" + str2 + ".so");
            return true;
        } catch (Error e16) {
            e16.toString();
            return false;
        } catch (Exception e17) {
            e17.toString();
            return false;
        }
    }

    public static void a(String str) {
        "setLibraryPath ".concat(String.valueOf(str));
        f27995c = str;
    }
}
