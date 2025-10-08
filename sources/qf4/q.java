package qf4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.wallet_core.ui.r1;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;
import wq4.k75;
import wq4.nh5;
import wq4.y76;
import yy0.j1;

/* loaded from: classes10.dex */
public class q implements u0 {

    /* renamed from: d */
    public p f336547d = null;

    /* renamed from: e */
    public WeakReference f336548e;

    /* renamed from: f */
    public WeakReference f336549f;

    /* renamed from: g */
    public g0 f336550g;

    public static boolean a(Activity activity, int i16, String str, n1 n1Var, Bundle bundle, boolean z16, DialogInterface.OnClickListener onClickListener, com.tencent.mm.wallet_core.g gVar, int i17) {
        if (i16 != 416) {
            m2.j("MicroMsg.RealnameVerifyUtil", "don't need realname verify", null);
            return false;
        }
        m2.j("MicroMsg.RealnameVerifyUtil", "need realname verify", null);
        return e(activity, n1Var, bundle, z16, onClickListener, gVar, i17, 2);
    }

    public static boolean d(Activity activity, int i16, k75 k75Var, Bundle bundle, boolean z16, DialogInterface.OnClickListener onClickListener, com.tencent.mm.wallet_core.g gVar, int i17, int i18) {
        if (i16 != 416) {
            m2.j("MicroMsg.RealnameVerifyUtil", "don't need realname verify", null);
            return false;
        }
        m2.j("MicroMsg.RealnameVerifyUtil", "need realname verify", null);
        if (k75Var == null) {
            return false;
        }
        m2.j("MicroMsg.RealnameVerifyUtil", "guide_flag = " + k75Var.f402954d + ";upload_credit_url=" + k75Var.f402958h, null);
        if (x8.D0("1", k75Var.f402954d + "")) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog", null);
            return g(activity, k75Var.f402955e, 0, k75Var.f402956f, k75Var.f402957g, bundle, z16, onClickListener, gVar, i17, i18);
        }
        if (x8.D0("2", k75Var.f402954d + "") && !x8.K0(k75Var.f402958h)) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showUploadCreditDialog", null);
            h(activity, k75Var.f402955e, k75Var.f402958h, k75Var.f402956f, k75Var.f402957g, z16, null);
            return true;
        }
        m2.e("MicroMsg.RealnameVerifyUtil", "guide_flag=" + k75Var.f402954d + ";upload_credit_url=null?" + x8.K0(k75Var.f402958h), null);
        return false;
    }

    public static boolean e(Activity activity, n1 n1Var, Bundle bundle, boolean z16, DialogInterface.OnClickListener onClickListener, com.tencent.mm.wallet_core.g gVar, int i16, int i17) {
        JSONObject jSONObjectOptJSONObject;
        String str;
        String str2;
        String strOptString;
        String strOptString2;
        com.tencent.mm.modelbase.o commReqResp;
        nh5 nh5Var;
        String str3 = "";
        if (n1Var == null || !(n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.o) || (commReqResp = ((com.tencent.mm.wallet_core.tenpay.model.o) n1Var).getCommReqResp()) == null || (nh5Var = ((y76) commReqResp.f66621b.f66604a).f414982d) == null) {
            jSONObjectOptJSONObject = null;
        } else {
            try {
                jSONObjectOptJSONObject = new JSONObject(j1.f(nh5Var));
            } catch (JSONException e16) {
                m2.n("MicroMsg.RealnameVerifyUtil", e16, "", new Object[0]);
            }
        }
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.has("real_name_info")) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject("real_name_info");
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("guide_flag", "0");
            String strOptString4 = jSONObjectOptJSONObject.optString("guide_wording");
            strOptString = jSONObjectOptJSONObject.optString("left_button_wording", activity.getString(R.string.sg));
            strOptString2 = jSONObjectOptJSONObject.optString("right_button_wording", activity.getString(R.string.x1));
            String strOptString5 = jSONObjectOptJSONObject.optString("upload_credit_url", "");
            str2 = strOptString3;
            str = strOptString5;
            str3 = strOptString4;
        } else {
            str = "";
            str2 = str;
            strOptString = str2;
            strOptString2 = strOptString;
        }
        m2.j("MicroMsg.RealnameVerifyUtil", "guide_flag = " + str2 + ";upload_credit_url=" + str, null);
        if ("1".equals(str2)) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog", null);
            return g(activity, str3, 0, strOptString, strOptString2, bundle, z16, onClickListener, gVar, i16, i17);
        }
        if ("2".equals(str2) && !x8.K0(str)) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showUploadCreditDialog", null);
            h(activity, str3, str, strOptString, strOptString2, z16, null);
            return true;
        }
        m2.e("MicroMsg.RealnameVerifyUtil", "guide_flag=" + str2 + ";upload_credit_url=null?" + x8.K0(str), null);
        return false;
    }

    public static boolean g(Activity activity, String str, int i16, String str2, String str3, Bundle bundle, boolean z16, DialogInterface.OnClickListener onClickListener, com.tencent.mm.wallet_core.g gVar, int i17, int i18) {
        DialogInterface.OnClickListener kVar;
        m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog call %d", Integer.valueOf(i16));
        int i19 = i16 < 0 ? 1 : i16;
        if (i19 == 0) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog click OK", null);
            Bundle bundle2 = bundle == null ? new Bundle() : bundle;
            bundle2.putInt("real_name_verify_mode", i19);
            bundle2.putInt("entry_scene", i17);
            com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle2, gVar);
            r1.t0(19, 1, x8.i1(), i17);
            return true;
        }
        String string = x8.K0(str2) ? activity.getString(R.string.sg) : str2;
        if (i19 < 0 || x8.K0(str3)) {
            return false;
        }
        if (onClickListener == null) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog use default calcel listener", null);
            kVar = new k(z16, activity, i18, i17);
        } else {
            kVar = onClickListener;
        }
        m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog show", null);
        if (i18 == 1) {
            r1.t0(7, 1, x8.i1(), i17);
        } else if (i18 == 2) {
            r1.t0(10, 1, x8.i1(), i17);
        }
        g0 g0VarA = e1.A(activity, str, "", str3, string, new l(bundle, i19, i17, activity, i18), kVar, R.color.aaq);
        if (g0VarA != null) {
            g0VarA.setCancelable(false);
        }
        return true;
    }

    public static boolean h(Activity activity, String str, String str2, String str3, String str4, boolean z16, DialogInterface.OnClickListener onClickListener) {
        if (x8.K0(str3)) {
            str3 = activity.getString(R.string.sg);
        }
        String str5 = str3;
        if (x8.K0(str4)) {
            str4 = activity.getString(R.string.x1);
        }
        String str6 = str4;
        if (onClickListener == null) {
            m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog use default calcel listener", null);
            onClickListener = new m(z16, activity);
        }
        g0 g0VarA = e1.A(activity, str, "", str6, str5, new n(str2, activity, z16), onClickListener, R.color.aaq);
        if (g0VarA == null) {
            return true;
        }
        g0VarA.setOnCancelListener(new o(z16, activity));
        g0VarA.setOnDismissListener(new b(z16, activity));
        g0VarA.setCanceledOnTouchOutside(false);
        return true;
    }

    public final void b() {
        if (this.f336550g != null) {
            m2.j("MicroMsg.RealnameVerifyUtil", "getDisclaimerCallback : close mDisclaimerDialog", null);
            this.f336550g = null;
        }
        if (this.f336549f != null) {
            m2.j("MicroMsg.RealnameVerifyUtil", "getDisclaimerCallback : clear mNetSceneMgr", null);
            this.f336549f.clear();
            this.f336549f = null;
        }
        if (this.f336548e != null) {
            m2.j("MicroMsg.RealnameVerifyUtil", "getDisclaimerCallback : clear mContextReference", null);
            this.f336548e.clear();
            this.f336548e = null;
        }
        m2.j("MicroMsg.RealnameVerifyUtil", "getDisclaimerCallback : clear getDisclaimerCallback", null);
        this.f336547d = null;
    }

    public final void c(int i16, int i17, String str, boolean z16) {
        WeakReference weakReference;
        m2.j("MicroMsg.RealnameVerifyUtil", "doGetDisclaimerCallback call", null);
        if (this.f336547d != null) {
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_WALLET_DISCLAIMER_NEED_AGERR_INT_SYNC, Integer.valueOf(!z16 ? 1 : 0));
            if (!this.f336547d.run(i16, i17, str, z16)) {
                m2.e("MicroMsg.RealnameVerifyUtil", "doGetDisclaimerCallback: errCode = " + i17 + ";errMsg = " + str, null);
                if (i16 == 3) {
                    if (x8.K0(str) && (weakReference = this.f336548e) != null && weakReference.get() != null) {
                        str = ((MMActivity) this.f336548e.get()).getString(R.string.l0g);
                    }
                    m2.e("MicroMsg.RealnameVerifyUtil", "show error dialog", null);
                    e1.F((Context) this.f336548e.get(), str, null, false, new j(this));
                    return;
                }
            }
            g0 g0Var = this.f336550g;
            if (g0Var != null) {
                g0Var.dismiss();
            }
            b();
        }
    }

    public boolean f(MMActivity mMActivity, int i16, w95.e eVar, p pVar, boolean z16, int i17, boolean z17) {
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().m(y2.USERINFO_WALLET_REALNAME_DISCLAIMER_QUERY_EXPIRED_TIME_LONG_SYNC, 0L)).longValue();
        if (jLongValue > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            r1.t0(5, 1, x8.i1(), i17);
            if (jCurrentTimeMillis < jLongValue) {
                m2.j("MicroMsg.RealnameVerifyUtil", "getDisclaimer query is not expired. expiredTime = " + jLongValue, null);
                return false;
            }
            m2.j("MicroMsg.RealnameVerifyUtil", "getDisclaimer query had expired. expiredTime = " + jLongValue, null);
        }
        if (mMActivity == null) {
            m2.e("MicroMsg.RealnameVerifyUtil", "context is null", null);
            return false;
        }
        if (eVar == null) {
            m2.e("MicroMsg.RealnameVerifyUtil", "netmgr is null", null);
        }
        return false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof pf4.d) {
            rg0.j1.i();
            rg0.j1.n().f345592b.a(385, this);
            WeakReference weakReference = this.f336549f;
            if (weakReference != null && weakReference.get() != null) {
                ((w95.e) this.f336549f.get()).b();
            }
            if (i16 == 0 && i17 == 0) {
                c(0, i17, str, true);
            } else {
                c(3, i17, str, false);
            }
        }
    }
}
