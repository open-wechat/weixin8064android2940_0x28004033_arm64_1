package c01;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import oq4.l;
import tw4.e1;

/* loaded from: classes9.dex */
public abstract class b {
    public static boolean a(Context context, String str) {
        if (str.length() > 16) {
            d(context, a.BeyondMaximumLength);
            return false;
        }
        if (x8.A0(str)) {
            e1.i(context, R.string.f48600hw2, R.string.hwx);
            return false;
        }
        if (x8.Z0(str)) {
            return true;
        }
        if (str.length() < 8 || str.length() >= 16) {
            d(context, a.NotReachMinimumLength);
        } else {
            d(context, a.DisallowShortNumericPassword);
        }
        return false;
    }

    public static void b(Context context, String str, int i16, boolean z16, int i17) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", !z16);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        intent.putExtra("KHalfScreenHeight", i17);
        intent.putExtra("KHalfScreenHeightPercent", -1.0f);
        if (i16 > 0) {
            l.n(context, "webview", ".ui.tools.WebViewUI", intent, i16);
        } else {
            l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    public static void c(Context context, String str, int i16, boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", !z16);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        if (i16 > 0) {
            l.n(context, "webview", ".ui.tools.WebViewUI", intent, i16);
        } else {
            l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    public static void d(Context context, a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            e1.i(context, R.string.hwv, R.string.hwx);
            return;
        }
        if (iOrdinal == 1) {
            e1.i(context, R.string.hww, R.string.hwx);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            e1.r(context, context.getString(R.string.k66), "");
        }
    }
}
