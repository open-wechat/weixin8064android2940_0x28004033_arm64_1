package bh3;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import wq4.pw2;

/* loaded from: classes7.dex */
public class g1 implements vo4.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f15993d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f15994e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15995f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15996g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15997h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f15998i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressDialog f15999m;

    /* renamed from: n, reason: collision with root package name */
    public long f16000n;

    /* renamed from: o, reason: collision with root package name */
    public xg3.c0 f16001o;

    public g1(Context context) {
        nh5.a.g(null, context != null);
        this.f15993d = context;
    }

    public static void a(g1 g1Var, String str, String str2, String str3, String str4) {
        g1Var.getClass();
        g1Var.f16001o = new xg3.c0(3, str, str2, str3, str4);
        rg0.j1.d().g(g1Var.f16001o);
        Context context = g1Var.f15993d;
        g1Var.f15999m = tw4.e1.P(context, "", context.getString(R.string.f46576zq), false, false, null);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, com.tencent.mm.storage.d3.k4(d3Var.h1()));
        rg0.j1.n().f345592b.a(3848, this);
        rg0.j1.n().f345592b.a(3889, this);
        rg0.j1.d().a(586, this);
        rg0.j1.n().f345592b.a(129, this);
        this.f15995f = z16;
        this.f15994e = d3Var;
        this.f15998i = rVar;
        this.f16000n = nt0.w1.j();
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50374x);
        h();
        if (((Activity) this.f15993d).getIntent().getBooleanExtra("key_need_rebind_xmail", false)) {
            e();
        }
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        int i16;
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_qqmailhelper_view");
        Context context = this.f15993d;
        if (zEquals) {
            Intent intent = new Intent();
            if (this.f15995f) {
                intent.putExtra("Chat_User", this.f15994e.h1());
                intent.putExtra("Chat_Mode", 1);
                intent.addFlags(67108864);
                ((Activity) context).setResult(-1, intent);
            } else {
                intent.putExtra("Chat_User", this.f15994e.h1());
                intent.putExtra("Chat_Mode", 1);
                intent.addFlags(67108864);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, context);
            }
            ((Activity) context).finish();
            return true;
        }
        if (str.equals("contact_info_qqmailhelper_compose")) {
            Intent intent2 = new Intent(context, (Class<?>) ComposeUI.class);
            if (this.f15995f) {
                intent2.putExtra("Chat_User", this.f15994e.h1());
                intent2.addFlags(67108864);
                ((Activity) context).setResult(-1, intent2);
            } else {
                intent2.putExtra("Chat_User", this.f15994e.h1());
                intent2.addFlags(67108864);
                Context context2 = this.f15993d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ContactWidgetQQMail", "composeMail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/qqmail/ui/ContactWidgetQQMail", "composeMail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            ((Activity) context).finish();
            return true;
        }
        if (str.equals("contact_info_qqmailhelper_top")) {
            boolean zV = ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h(str)).V();
            if (zV) {
                nt0.b2.q0("qqmail", true, true);
            } else {
                nt0.b2.y0("qqmail", true, true);
            }
            if (zV) {
                this.f16000n |= 262144;
            } else {
                this.f16000n &= -262145;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f16000n));
            mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", this.f16000n);
            i16 = zV ? 1 : 2;
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 84;
            pw2Var.f407715e = i16;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "switch ext change : isTop open = " + zV + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
            return true;
        }
        if (!str.equals("contact_info_qqmailhelper_mute")) {
            if (str.equals("contact_info_qqmailhelper_recv_remind")) {
                rg0.j1.n().f345592b.g(new xg3.f0(((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h(str)).V(), ""));
                return true;
            }
            if (str.equals("contact_info_qqmailhelper_clear_data")) {
                tw4.e1.t(context, context.getString(R.string.bcw), "", new a1(this), null);
                return true;
            }
            if (str.equals("contact_info_qqmailhelper_install")) {
                e();
                return true;
            }
            if (str.equals("contact_info_qqmailhelper_uninstall")) {
                tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new b1(this), null);
                return true;
            }
            if (str.equals("contact_info_qqmailhelper_account")) {
                e();
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetQQMail", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        boolean zV2 = ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h(str)).V();
        if (zV2) {
            nt0.b2.m0(this.f15994e, true);
        } else {
            nt0.b2.v0(this.f15994e, true);
        }
        if (zV2) {
            this.f16000n |= 131072;
        } else {
            this.f16000n &= -131073;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f16000n));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", this.f16000n);
        i16 = zV2 ? 1 : 2;
        pw2 pw2Var2 = new pw2();
        pw2Var2.f407714d = 83;
        pw2Var2.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var2));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "switch ext change : isMute open = " + zV2 + " item value = " + pw2Var2.f407715e + " functionId = " + pw2Var2.f407714d, null);
        return true;
    }

    public final void d(String str, String str2, String str3) {
        Context context = this.f15993d;
        View viewInflate = View.inflate(context, R.layout.f45447cj3, null);
        tw4.e1.p(context, context.getString(R.string.f46941bg0), viewInflate, new e1(this, (EditText) viewInflate.findViewById(R.id.mgd), str, str2, str3));
    }

    public final void e() {
        Context context = this.f15993d;
        this.f15999m = tw4.e1.P(context, "", context.getString(R.string.f46576zq), false, false, null);
        rg0.j1.d().g(new xg3.e0(f()));
    }

    public final String f() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EXT_BIND_XMAIL_STRING_SYNC, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "last bind xmail %s", str);
        return str;
    }

    public final void g(boolean z16, String str) {
        int i16;
        int iO = nt0.w1.o();
        if (z16) {
            i16 = iO & (-2);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_BIND_XMAIL_STRING_SYNC, str);
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_EXT_USER_STATUS_INT_SYNC;
            rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) | 2));
            rg0.j1.n().f345592b.g(new xg3.f0(true, ""));
        } else {
            i16 = iO | 1;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_BIND_XMAIL_STRING_SYNC, "");
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_EXT_USER_STATUS_INT_SYNC;
            rg0.j1.u().d().x(y2Var2, Integer.valueOf(r2VarD2.r(y2Var2, 0) & (-3)));
            yg3.e.b();
        }
        int i17 = i16;
        rg0.j1.u().d().w(34, Integer.valueOf(i17));
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i17, "", 0, "", 0));
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
    }

    public final void h() {
        this.f15996g = (nt0.w1.o() & 1) == 0;
        this.f15997h = x8.q1((Integer) rg0.j1.u().d().l(17, null)) == 1;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h("contact_info_header_helper");
        String strH1 = this.f15994e.h1();
        String strL2 = this.f15994e.l2();
        Context context = this.f15993d;
        helperHeaderPreference.T(strH1, strL2, context.getString(R.string.f46943bg2));
        helperHeaderPreference.V(this.f15996g ? 1 : 0);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_install", this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_view", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_compose", !this.f15996g);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h("contact_info_qqmailhelper_recv_remind");
        if (checkBoxPreference != null) {
            checkBoxPreference.W(this.f15997h);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_recv_remind", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_download_mgr_view", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_clear_data", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_uninstall", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_account", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_top", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_mute", !this.f15996g);
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).m("contact_info_qqmailhelper_remind_footer", !this.f15996g);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h("contact_info_qqmailhelper_account");
        if (this.f15996g) {
            preferenceH.M(8);
            preferenceH.H(false);
            String strF = f();
            int iIntValue = ((Integer) rg0.j1.u().d().l(9, 0)).intValue();
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_EXT_USER_STATUS_INT_SYNC, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "bindXMail %s, bindQQ %d, extUserStatus %d", strF, Integer.valueOf(iIntValue), Integer.valueOf(iR));
            if (x8.K0(strF)) {
                if (iIntValue != 0) {
                    preferenceH.P(rj.v.a(iIntValue) + "@qq.com");
                } else {
                    preferenceH.P(context.getString(R.string.bfw));
                    preferenceH.M(0);
                    preferenceH.H(true);
                }
            } else if ((iR & 2) != 0) {
                preferenceH.P(strF);
            } else {
                preferenceH.P(context.getString(R.string.bfw));
                preferenceH.M(0);
                preferenceH.H(true);
            }
        }
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h("contact_info_qqmailhelper_top")).W(this.f15994e.z2());
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f15998i).h("contact_info_qqmailhelper_mute")).W(nt0.b2.N(this.f15994e));
        ((com.tencent.mm.ui.base.preference.h0) this.f15998i).notifyDataSetChanged();
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 291) {
            if (i17 != -1 || intent == null) {
                return;
            }
            g(true, intent.getStringExtra("Key_Bind_XMail"));
            h();
            return;
        }
        if (i16 == 292) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (bundleExtra != null) {
                String string = bundleExtra.getString("key_qq_mail");
                String string2 = bundleExtra.getString("key_bind_ticket");
                boolean z16 = bundleExtra.getBoolean("key_need_second_pwd", false);
                String string3 = bundleExtra.getString("key_second_pwd_key");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "mail %s, ticket %s, needSecondPwd %s, secPwdKey %s", string, string2, Boolean.valueOf(z16), string3);
                if (x8.N0(string, string2)) {
                    return;
                }
                Context context = this.f15993d;
                if (!z16) {
                    tw4.e1.s(context, context.getString(R.string.bfx), "", new d1(this, string, string2));
                } else if (x8.K0(string3)) {
                    co.a.makeText(context, context.getString(R.string.is6), 1).show();
                } else {
                    tw4.e1.s(context, context.getString(R.string.bfx), "", new c1(this, string, string2, string3));
                }
            }
        }
    }

    @Override // vo4.a
    public boolean onDetach() {
        rg0.j1.n().f345592b.s(3848, this);
        rg0.j1.n().f345592b.s(3889, this);
        rg0.j1.d().s(586, this);
        rg0.j1.n().f345592b.s(129, this);
        ProgressDialog progressDialog = this.f15999m;
        if (progressDialog == null) {
            return true;
        }
        progressDialog.dismiss();
        this.f15999m = null;
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f15999m;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f15999m = null;
        }
        int type = n1Var.getType();
        Context context = this.f15993d;
        if (type == 3848) {
            if (i16 != 0 || i17 != 0) {
                co.a.makeText(context, x8.K0(str) ? context.getString(R.string.is6) : str, 0).show();
                return;
            }
            xg3.m0 m0Var = (xg3.m0) ((xg3.e0) n1Var).f423429d.f66621b.f66604a;
            String str2 = m0Var.f423485e;
            String str3 = m0Var.f423486f;
            String str4 = m0Var.f423484d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "wxMail %s, wxLoginUrl %s, qqLoginUrl %s", str2, str3, str4);
            if (x8.K0(str2)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str3);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, 292);
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClass(context, PrepareBindXMailUI.class);
            intent2.putExtra("Key_WeXin_Mail", str2);
            intent2.putExtra("Key_QQMail_Login_Url", str4);
            intent2.putExtra("Key_Last_Bind_Mail", f());
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(291);
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ContactWidgetQQMail", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            return;
        }
        if (n1Var.getType() == 3889) {
            if (i16 != 0 || i17 != 0) {
                co.a.makeText(context, x8.K0(str) ? context.getString(R.string.is8) : str, 0).show();
                return;
            } else {
                g(false, null);
                h();
                return;
            }
        }
        if (n1Var.getType() != 586) {
            if (n1Var.getType() == 129) {
                if (i16 != 0 || i17 != 0) {
                    if (i17 == -31) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
                        r1Var.t(context.getString(R.string.f46941bg0));
                        r1Var.f(Boolean.TRUE);
                        r1Var.b(new f1(this));
                        r1Var.o();
                    } else {
                        co.a.makeText(context, x8.K0(str) ? context.getString(R.string.f46450w8) : str, 0).show();
                    }
                }
                h();
                return;
            }
            return;
        }
        if (n1Var != this.f16001o) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetQQMail", "not my scene, ignore", null);
            return;
        }
        xg3.c0 c0Var = (xg3.c0) n1Var;
        int i18 = ((xg3.f) c0Var.f423412d.f66621b.f66604a).f423432e;
        String str5 = c0Var.f423414f;
        if (i16 == 0 && i17 == 0 && i18 == 0) {
            co.a.makeText(context, context.getString(R.string.is7), 0).show();
            g(true, str5);
            h();
            ((ug3.s) bv4.n0.c(ug3.s.class)).aa().f();
            return;
        }
        if (i18 != -39006) {
            co.a.makeText(context, x8.K0(str) ? context.getString(R.string.is6) : str, 1).show();
        } else {
            co.a.makeText(context, x8.K0(str) ? context.getString(R.string.hou) : str, 0).show();
            d(str5, c0Var.f423415g, c0Var.f423416h);
        }
    }
}
