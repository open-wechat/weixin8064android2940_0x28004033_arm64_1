package j01;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.GateWayMobileUI;
import com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.MMBottomButtonList;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;
import kotlin.jvm.internal.o;
import oq4.l;
import vn.w0;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f275271a = new h();

    public static final void a(h hVar, AppCompatActivity appCompatActivity, int i16) {
        String str;
        hVar.getClass();
        i iVar = i.f275272f;
        if (i16 == 5001) {
            hVar.c(appCompatActivity, appCompatActivity.getString(R.string.l8n) + k2.d());
            return;
        }
        if (i16 == 5002) {
            hVar.c(appCompatActivity, appCompatActivity.getString(R.string.l8k) + k2.d());
            return;
        }
        if (i16 != 5004) {
            if (i16 == 5005) {
                GateWayMobileUI.f69032o.a(appCompatActivity, new Intent(appCompatActivity, (Class<?>) RegByMobileRegAIOUI.class));
                return;
            }
            return;
        }
        String strD = k2.d();
        String str2 = w0.k() + '_' + System.currentTimeMillis();
        String strE = k2.e();
        cv0.a aVarA = cv0.b.a(strE);
        if (aVarA != null) {
            String countryName = aVarA.f206380c;
            o.f(countryName, "countryName");
            String str3 = aVarA.f206379b;
            str = countryName;
            strE = str3;
        } else {
            str = "";
        }
        String string = appCompatActivity.getString(R.string.lse, strD, str2, strE, str);
        o.f(string, "getString(...)");
        hVar.c(appCompatActivity, string);
    }

    public static final MMBottomButtonList b(AppCompatActivity context, List moreMenuList) {
        o.g(context, "context");
        o.g(moreMenuList, "moreMenuList");
        MMBottomButtonList mMBottomButtonList = new MMBottomButtonList(context, null, 0, 6, null);
        if (!i9.LoginPasswordReset.h()) {
            String string = mMBottomButtonList.getContext().getString(R.string.f48596hv3);
            o.f(string, "getString(...)");
            mMBottomButtonList.a(string, new a(context));
        }
        if (k2.l()) {
            String string2 = context.getString(R.string.f48240gi3);
            o.f(string2, "getString(...)");
            mMBottomButtonList.a(string2, new b(context));
        }
        if (!moreMenuList.isEmpty()) {
            if (moreMenuList.size() > 1) {
                i1 i1Var = new i1((Context) context, 1, false);
                i1Var.f198461i = new e(moreMenuList);
                i1Var.f198469q = new f(context);
                i1Var.f198453d = g.f275270d;
                String string3 = context.getString(R.string.lrm);
                o.f(string3, "getString(...)");
                mMBottomButtonList.a(string3, new c(i1Var));
            } else {
                i iVar = (i) moreMenuList.get(0);
                String string4 = context.getString(iVar.f275278e);
                o.f(string4, "getString(...)");
                mMBottomButtonList.a(string4, new d(context, iVar));
            }
        }
        return mMBottomButtonList;
    }

    public final void c(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("KRightBtn", true);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }
}
