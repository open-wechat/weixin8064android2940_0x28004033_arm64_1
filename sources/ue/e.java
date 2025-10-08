package ue;

import android.os.Looper;
import android.webkit.URLUtil;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes6.dex */
public abstract class e {
    public static final String a(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        kotlin.jvm.internal.o.g(name, "name");
        return b(jSONObject, name, "");
    }

    public static final String b(JSONObject jSONObject, String name, String fallback) {
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(fallback, "fallback");
        Object objOpt = jSONObject.opt(name);
        return objOpt instanceof String ? (String) objOpt : fallback;
    }

    public static final boolean c(String str, String prefix, boolean z16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        if (n0.K(prefix)) {
            return false;
        }
        if (!z16) {
            if (URLUtil.isHttpUrl(str)) {
                str = str.substring(7);
                kotlin.jvm.internal.o.f(str, "substring(...)");
            } else if (URLUtil.isHttpsUrl(str)) {
                str = str.substring(8);
                kotlin.jvm.internal.o.f(str, "substring(...)");
            }
        }
        return a0.d(str, prefix);
    }

    public static boolean d(String str, String prefix, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        if (!z16) {
            if (URLUtil.isHttpUrl(str)) {
                str = str.substring(7);
                kotlin.jvm.internal.o.f(str, "substring(...)");
            } else if (URLUtil.isHttpsUrl(str)) {
                str = str.substring(8);
                kotlin.jvm.internal.o.f(str, "substring(...)");
            }
        }
        return a0.d(str, prefix);
    }

    public static final void e(di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        if (kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            block.invoke();
        } else {
            x3.h(new d(block));
        }
    }
}
