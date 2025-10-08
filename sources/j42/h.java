package j42;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.Calendar;
import java.util.Date;
import pp2.f5;
import wq4.xy0;

/* loaded from: classes2.dex */
public abstract class h {
    public static final String a(Context context, long j16, int i16) throws Resources.NotFoundException {
        String strValueOf;
        String strValueOf2;
        kotlin.jvm.internal.o.g(context, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j16));
        int i17 = calendar.get(11);
        if (i17 < 10) {
            strValueOf = "0" + i17;
        } else {
            strValueOf = String.valueOf(i17);
        }
        int i18 = calendar.get(12);
        if (i18 < 10) {
            strValueOf2 = "0" + i18;
        } else {
            strValueOf2 = String.valueOf(i18);
        }
        String string = context.getResources().getString(i16, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), strValueOf, strValueOf2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public static final void b(Activity activity, String str) {
        try {
            m2.j("FinderExt", "[handleShareJumpErrorDirect] json = " + str, null);
            lf0.g gVar = new lf0.g(str);
            int i16 = gVar.getInt("link_type");
            if (i16 == 1) {
                e(activity, gVar.a("link_h5").optString("link"));
            } else if (i16 == 2) {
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
                f(activity, xy0Var);
            }
        } catch (Exception e16) {
            m2.j("FinderExt", "[handleShareJumpErrorDirect] catch exception:" + e16.getMessage(), null);
        }
    }

    public static final void c(Activity activity, String errMsg) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        if (x8.K0(errMsg)) {
            return;
        }
        try {
            m2.j("FinderExt", "[handleShareJumpErrorUi] json = ".concat(errMsg), null);
            if (new lf0.g(errMsg).getInt("show_type") != 1) {
                return;
            }
            b(activity, errMsg);
        } catch (Exception e16) {
            m2.j("FinderExt", "[handleShareJumpErrorUi] catch exception:" + e16.getMessage(), null);
        }
    }

    public static final void d(MMActivity mMActivity, boolean z16) {
        kotlin.jvm.internal.o.g(mMActivity, "<this>");
        mMActivity.setActionbarColor(a3.a(R.color.a9e));
        androidx.appcompat.app.b supportActionBar = mMActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        if (z16) {
            return;
        }
        View decorView = mMActivity.getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        com.tencent.mm.ui.t0.a(mMActivity, false);
        mMActivity.updataStatusBarIcon(oj.C());
    }

    public static final void e(Activity activity, String str) {
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        x3.i(new ue.d(new f(activity)), 800L);
    }

    public static final void f(Activity activity, xy0 xy0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", xy0Var.getString(0));
        bundle.putString("query", xy0Var.getString(2));
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, xy0Var.getString(1));
        bundle.putInt("nextAnimIn", R.anim.i);
        bundle.putInt("currentAnimOut", R.anim.ed);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        String string = xy0Var.getString(3);
        if (a1Var.G(activity, bundle, !(string == null || string.length() == 0), new g(activity, xy0Var))) {
            return;
        }
        e(activity, xy0Var.getString(3));
    }

    public static final void g(Context context) {
        kotlin.jvm.internal.o.g(context, "<this>");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://weixin.qq.com/cgi-bin/readtemplate?t=page/agreement/finder_live_user_event");
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
