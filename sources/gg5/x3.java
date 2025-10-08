package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.xwebutil.XWebMMkvWrapper;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class x3 {

    /* renamed from: a */
    public static com.tencent.xweb.v f247090a;

    /* renamed from: b */
    public static Context f247091b;

    public static SharedPreferences a(String str, boolean z16) {
        if (f247090a != null) {
            XWebMMkvWrapper xWebMMkvWrapper = null;
            try {
                r4 r4VarL = z16 ? r4.L(str) : r4.I(str, 2, null);
                if (r4VarL != null) {
                    xWebMMkvWrapper = new XWebMMkvWrapper(r4VarL);
                }
            } catch (Throwable th6) {
                w3.d("XWebSharedPreferenceUtil", "getMMKVSharedPreferences, SPProvider get sp error", th6);
            }
            if (xWebMMkvWrapper != null) {
                return xWebMMkvWrapper;
            }
            w3.g("XWebSharedPreferenceUtil", "getMMKVSharedPreferences, get null from SPProvider");
            t0.d(176L, 1);
        } else {
            t0.d(177L, 1);
        }
        return h(str);
    }

    public static SharedPreferences b(String str) {
        return a("xweb_scheduler_" + str, false);
    }

    public static SharedPreferences c() {
        return h("xwalk_reader_record");
    }

    public static SharedPreferences d() {
        return h("xweb_multi_process");
    }

    public static SharedPreferences e(String str) {
        return h("xwalk_plugin_version_info_" + str);
    }

    public static SharedPreferences f() {
        return h("xweb_debug");
    }

    public static SharedPreferences g() {
        return h("libxwalkcore");
    }

    public static SharedPreferences h(String str) {
        Context context = f247091b;
        if (context != null) {
            return context.getSharedPreferences(str, 4);
        }
        w3.g("XWebSharedPreferenceUtil", "safeGetProcessSharedPreferences, application context is null");
        return null;
    }

    public static void i(Context context) {
        if (context != null) {
            f247091b = XWalkEnvironment.b(context);
            w3.f("XWebSharedPreferenceUtil", "setApplicationContext:" + f247091b);
        }
    }
}
