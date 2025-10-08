package com.tencent.mm.pluginsdk.model.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;
import tq4.lf;

/* loaded from: classes9.dex */
public abstract class k1 {
    public static void a(int i16, String str, String str2, int i17, w4 w4Var, int i18) {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        int i19 = 2;
        if (i17 == 2) {
            i19 = 1;
        } else if (i17 != 5 && i17 != 27) {
            i19 = 0;
        }
        String str3 = str2 == null ? "" : str2;
        String str4 = str == null ? "" : str;
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            Objects.toString(w4Var);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24194, Integer.valueOf(i16), str4, str3, Integer.valueOf(i19), Integer.valueOf(w4Var.f178895d), Integer.valueOf(i18));
    }

    public static String b(Context context, String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppUtilities", "buildSourceUrl fail, invalid arguments", null);
            return null;
        }
        String strN = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        if (strN == null || strN.length() == 0) {
            strN = "zh_CN";
        } else if (strN.equals("en")) {
            strN = "en_US";
        }
        return context.getString(R.string.hf_, str, Integer.valueOf(lf.f366626g), strN, vn.q.f384892a, str2);
    }

    public static String c(Activity activity) {
        String packageName;
        Uri referrer;
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            packageName = callingActivity.getPackageName();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppUtilities", "get calling activity, %s", packageName);
        } else {
            packageName = "";
        }
        if (x8.K0(packageName)) {
            try {
                Object objA = new xn.b(activity, "mReferrer", null).a();
                if (objA != null) {
                    packageName = (String) objA;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppUtilities", "get referrer, %s", packageName);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppUtilities", e16, "get mReferrer error", new Object[0]);
            }
        }
        if (!x8.K0(packageName) || (referrer = activity.getReferrer()) == null) {
            return packageName;
        }
        String authority = referrer.getAuthority();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppUtilities", "get referrer, %s", authority);
        return authority;
    }

    public static String d(Context context, String str) {
        Signature[] signatureArrA = c.a(context, str, false);
        if (signatureArrA != null && signatureArrA.length != 0) {
            return rj.k.g(signatureArrA[0].toByteArray());
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppUtilities", "signs is null", null);
        return null;
    }

    public static String e(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str.toLowerCase());
        stringBuffer.append("mMHc ItnStR");
        return rj.k.g(stringBuffer.toString().getBytes());
    }

    public static boolean f(Context context, String str) {
        return zc1.b.a(context, str) != null;
    }

    public static void g(Bundle bundle) {
        if (bundle != null) {
            bundle.putString(ConstantsAPI.Token.WX_TOKEN_KEY, ConstantsAPI.Token.WX_TOKEN_VALUE_MSG);
        }
    }

    public static void h(Bundle bundle) {
        if (bundle != null) {
            bundle.putString(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, "wechat");
        }
    }

    public static void i(Bundle bundle, String str) {
        if (bundle != null) {
            bundle.putString(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, "wechat");
            if (x8.K0(str)) {
                return;
            }
            bundle.putString(ConstantsAPI.Token.WX_LAUNCH_PARAM_KEY, str);
        }
    }
}
