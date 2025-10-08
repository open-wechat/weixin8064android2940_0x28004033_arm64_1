package qp2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import b32.a1;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.f5;
import wq4.xy0;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a */
    public static final m f338759a = new m();

    public static void b(m mVar, int i16, String str, int i17, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        mVar.getClass();
        if (i16 != -5003 || str == null) {
            return;
        }
        Context contextXg = ((w6) ((f5) n0.c(f5.class))).Xg();
        Activity activity = contextXg instanceof Activity ? (Activity) contextXg : null;
        if (activity != null) {
            f338759a.a(activity, str, i17);
        }
    }

    public final boolean a(Activity context, String str, int i16) {
        lf0.g gVar;
        int i17;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            m2.j("FinderCgiChecker", "[doJump] errMsg = " + str, null);
            gVar = new lf0.g(str);
            i17 = gVar.getInt("link_type");
        } catch (Exception e16) {
            m2.e("FinderCgiChecker", "[doJump] catch exception:" + e16.getMessage(), null);
        }
        if (i17 == 1) {
            c(context, gVar.a("link_h5").optString("link"), i16);
            return true;
        }
        if (i17 != 2) {
            return false;
        }
        lf0.g gVarA = gVar.a("link_lite_app");
        String strOptString = gVarA.optString(ConstantsKinda.INTENT_LITEAPP_APPID);
        String strOptString2 = gVarA.optString(WxaLiteAppInfo.KEY_PAGE);
        String strOptString3 = gVarA.optString("query");
        String strOptString4 = gVarA.optString("default_url");
        String strOptString5 = gVarA.optString("ext_info");
        xy0 xy0Var = new xy0();
        xy0Var.set(0, strOptString);
        xy0Var.set(1, strOptString2);
        xy0Var.set(2, strOptString3);
        xy0Var.set(3, strOptString4);
        xy0Var.set(4, strOptString5);
        d(context, xy0Var, i16);
        return true;
    }

    public final void c(Activity context, String str, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (str == null || str.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, i16);
    }

    public final void d(Activity activity, xy0 xy0Var, int i16) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", xy0Var.getString(0));
        bundle.putString("query", xy0Var.getString(2));
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, xy0Var.getString(1));
        bundle.putInt("nextAnimIn", R.anim.i);
        bundle.putInt("currentAnimOut", R.anim.ed);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        String string = xy0Var.getString(3);
        if (a1Var.G(activity, bundle, !(string == null || string.length() == 0), new l(activity, xy0Var, i16))) {
            return;
        }
        c(activity, xy0Var.getString(3), i16);
    }
}
