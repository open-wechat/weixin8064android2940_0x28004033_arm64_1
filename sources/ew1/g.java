package ew1;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.widget.TextView;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f224358a = new g();

    public final String a(String str) {
        if (str == null) {
            str = "";
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        o.f(strReplaceAll, "replaceAll(...)");
        byte[] bytes = strReplaceAll.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        o.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final void b(Context context, String appId, String str, String str2, String str3) {
        o.g(context, "context");
        o.g(appId, "appId");
        try {
            m2.j("SportUtils", "openLiteApp() called with: appId = " + appId + ", page = " + str + ", query = " + str2 + " minVersion= " + str3, null);
            Bundle bundle = new Bundle();
            bundle.putString("appId", appId);
            if (str == null) {
                str = "";
            }
            bundle.putString(WxaLiteAppInfo.KEY_PAGE, str);
            if (str2 == null) {
                str2 = "";
            }
            bundle.putString("query", str2);
            if (str3 == null) {
                str3 = "";
            }
            bundle.putString("minVersion", str3);
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).ae(context, bundle, true, false, new d(context));
        } catch (Exception e16) {
            m2.e("SportUtils", "openLiteApp, fail, reason:" + e16.getMessage(), null);
        }
    }

    public final void c(TextView textView, float f16) {
        o.g(textView, "textView");
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        textView.setTextSize(1, (f16 * displayMetrics.density) / context.getResources().getDisplayMetrics().density);
    }
}
