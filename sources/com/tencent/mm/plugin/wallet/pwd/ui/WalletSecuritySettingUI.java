package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.oj;
import dl.jx;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class WalletSecuritySettingUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f168926f;

    /* renamed from: g, reason: collision with root package name */
    public WalletSecuritySettingHeaderPref f168927g;

    /* renamed from: h, reason: collision with root package name */
    public IconPreference f168928h;

    /* renamed from: i, reason: collision with root package name */
    public IconPreference f168929i;

    /* renamed from: m, reason: collision with root package name */
    public IconPreference f168930m;

    /* renamed from: n, reason: collision with root package name */
    public IconPreference f168931n;

    /* renamed from: o, reason: collision with root package name */
    public IconPreference f168932o;

    /* renamed from: p, reason: collision with root package name */
    public q2 f168933p;

    /* renamed from: q, reason: collision with root package name */
    public x2 f168934q;

    /* renamed from: r, reason: collision with root package name */
    public w2 f168935r;

    /* renamed from: s, reason: collision with root package name */
    public t2 f168936s;

    /* renamed from: t, reason: collision with root package name */
    public p2 f168937t;

    /* renamed from: u, reason: collision with root package name */
    public ProgressDialog f168938u;

    /* renamed from: e, reason: collision with root package name */
    public boolean f168925e = true;

    /* renamed from: v, reason: collision with root package name */
    public int f168939v = 0;

    /* renamed from: w, reason: collision with root package name */
    public final Map f168940w = new HashMap();

    public final void M6(String str, IconPreference iconPreference) {
        if (iconPreference == null) {
            return;
        }
        Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(str);
        if (bitmapFa != null) {
            iconPreference.T = new BitmapDrawable(getContext().getResources(), bitmapFa);
        } else {
            if (x8.K0(str)) {
                return;
            }
            o2 o2Var = new o2(this, iconPreference);
            ((HashMap) this.f168940w).put(str, o2Var);
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, o2Var);
        }
    }

    public final void N6(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletSecuritySettingUI", "security info json is null", null);
            String string = getString(R.string.kyr);
            ProgressDialog progressDialog = this.f168938u;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f168938u.dismiss();
            }
            tw4.e1.F(this, string, "", false, new n2(this));
            return;
        }
        try {
            this.f168926f = getPreferenceScreen();
            if (jSONObject.has("basic_security_item")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("basic_security_item");
                q2 q2Var = new q2(this, null);
                this.f168933p = q2Var;
                q2Var.f169045a = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                this.f168933p.f169046b = jSONObject2.optString("desc");
                q2 q2Var2 = this.f168933p;
                jSONObject2.optString("logo_url");
                q2Var2.getClass();
            }
            if (jSONObject.has("wallet_lock_info")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("wallet_lock_info");
                x2 x2Var = new x2(this, null);
                this.f168934q = x2Var;
                x2Var.f169098a = jSONObject3.optString("wallet_lock_title");
                this.f168934q.f169099b = jSONObject3.optString("wallet_lock_desc");
                this.f168934q.f169100c = jSONObject3.getString("wallet_lock_logo_url");
                x2 x2Var2 = this.f168934q;
                jSONObject3.optInt("wallet_lock_status");
                x2Var2.getClass();
                this.f168934q.f169101d = jSONObject3.optString("wallet_lock_status_name");
                x2 x2Var3 = this.f168934q;
                jSONObject3.optBoolean("is_open_touch_pay", false);
                x2Var3.getClass();
            }
            if (jSONObject.has("property_security_info")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("property_security_info");
                w2 w2Var = new w2(this, null);
                this.f168935r = w2Var;
                w2Var.f169086a = jSONObject4.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                this.f168935r.f169087b = jSONObject4.optString("desc", "");
                this.f168935r.f169088c = jSONObject4.optString("logo_url", "");
                w2 w2Var2 = this.f168935r;
                jSONObject4.optInt("status", 0);
                w2Var2.getClass();
                this.f168935r.f169089d = jSONObject4.optString("status_name");
                this.f168935r.f169090e = jSONObject4.optInt("jump_type");
                this.f168935r.f169091f = jSONObject4.optString("jump_h5_url");
                this.f168935r.f169092g = jSONObject4.optString("tinyapp_username");
                this.f168935r.f169093h = jSONObject4.optString("tinyapp_path");
            }
            if (jSONObject.has("safe_manager_info")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("safe_manager_info");
                if (this.f168936s == null) {
                    this.f168936s = new t2(this, this);
                }
                this.f168936s.f169058a = jSONObject5.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                this.f168936s.f169059b = jSONObject5.optString("desc", "");
                this.f168936s.f169060c = jSONObject5.optString("logo_url", "");
                this.f168936s.f169062e = jSONObject5.optString("installed_status_name");
                this.f168936s.f169061d = jSONObject5.optString("uninstall_status_name");
                this.f168936s.f169063f = jSONObject5.optString("protected_mode_name");
                this.f168936s.f169064g = jSONObject5.optString("jump_h5_url");
                t2 t2Var = this.f168936s;
                t2Var.getClass();
                if (com.tencent.mm.pluginsdk.model.app.k1.f(this, "com.tencent.qqpimsecure")) {
                    t2Var.f169065h = 3;
                    ((rd5.t0) rd5.t0.f344539d).i(new s2(t2Var), "check_qq_security_status");
                } else {
                    t2Var.f169065h = 0;
                }
            }
            if (jSONObject.has("balance_privacy_info")) {
                JSONObject jSONObject6 = jSONObject.getJSONObject("balance_privacy_info");
                p2 p2Var = new p2(this, null);
                this.f168937t = p2Var;
                p2Var.f169036a = jSONObject6.optString("icon", "");
                this.f168937t.f169037b = jSONObject6.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                this.f168937t.f169038c = jSONObject6.optString("desc", "");
                p2 p2Var2 = this.f168937t;
                jSONObject6.optInt("switch_state");
                p2Var2.getClass();
                this.f168937t.f169039d = jSONObject6.optString("switch_state_info");
            }
            com.tencent.mm.wallet_core.model.p1.c().d(jSONObject);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLETLOCK_CURRENT_JSON_TYPE_STRING_SYNC, jSONObject.toString());
            Q6();
            T6();
            P6();
            R6();
            S6();
            O6();
            ((com.tencent.mm.ui.base.preference.h0) this.f168926f).notifyDataSetChanged();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletSecuritySettingUI", e16, "", new Object[0]);
            String string2 = getString(R.string.kyr);
            ProgressDialog progressDialog2 = this.f168938u;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                this.f168938u.dismiss();
            }
            tw4.e1.F(this, string2, "", false, new n2(this));
        }
        ProgressDialog progressDialog3 = this.f168938u;
        if (progressDialog3 == null || !progressDialog3.isShowing()) {
            return;
        }
        this.f168938u.dismiss();
    }

    public final void O6() {
        if (this.f168937t == null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("balance_privacy_info", true);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("balance_privacy_info", false);
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("balance_privacy_info");
        this.f168932o = iconPreference;
        M6(this.f168937t.f169036a, iconPreference);
        this.f168932o.S(this.f168937t.f169037b);
        this.f168932o.P(this.f168937t.f169039d);
        this.f168932o.W(this.f168937t.f169038c);
        this.f168932o.X(0);
    }

    public final void P6() {
        ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_digital_certificate", false);
        this.f168928h = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("wallet_security_digital_certificate");
        com.tencent.mm.wallet_core.model.p1.c().getClass();
        rg0.j1.i();
        if (!(((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLETDIGITAL_CERT_SHOW_INT_SYNC, 0)).intValue() > 0)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_digital_certificate", true);
            return;
        }
        if (this.f168928h == null) {
            return;
        }
        com.tencent.mm.wallet_core.model.p1 p1VarC = com.tencent.mm.wallet_core.model.p1.c();
        p1VarC.getClass();
        if (!(!x8.K0(com.tencent.mm.wallet_core.model.p1.b()) && p1VarC.f200619a > 0)) {
            this.f168928h.O(R.string.kyx);
        } else if (x8.K0(com.tencent.mm.wallet_core.model.p1.c().f200622d)) {
            this.f168928h.O(R.string.kyw);
        } else {
            this.f168928h.P(com.tencent.mm.wallet_core.model.p1.c().f200622d);
        }
        M6(com.tencent.mm.wallet_core.model.p1.c().f200623e, this.f168928h);
        this.f168928h.S(com.tencent.mm.wallet_core.model.p1.c().f200621c);
        this.f168928h.W(com.tencent.mm.wallet_core.model.p1.c().f200620b);
        this.f168928h.X(0);
    }

    public final void Q6() {
        TextView textView;
        WalletSecuritySettingHeaderPref walletSecuritySettingHeaderPref = (WalletSecuritySettingHeaderPref) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("wallet_security_basic_info");
        this.f168927g = walletSecuritySettingHeaderPref;
        q2 q2Var = this.f168933p;
        if (q2Var != null) {
            String str = q2Var.f169045a;
            String str2 = q2Var.f169046b;
            q2Var.getClass();
            walletSecuritySettingHeaderPref.Q = str;
            walletSecuritySettingHeaderPref.R = str2;
            walletSecuritySettingHeaderPref.S = null;
            walletSecuritySettingHeaderPref.T();
            this.f168933p.getClass();
            if (!x8.K0(null) || (textView = this.f168927g.N) == null) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public final void R6() {
        this.f168929i = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("wallet_security_pay_guard");
        if (this.f168936s == null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_pay_guard", true);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_pay_guard", false);
        M6(this.f168936s.f169060c, this.f168929i);
        this.f168929i.S(this.f168936s.f169058a);
        t2 t2Var = this.f168936s;
        int i16 = t2Var.f169065h;
        String str = i16 == 0 ? t2Var.f169061d : i16 == 1 ? t2Var.f169062e : i16 == 3 ? null : t2Var.f169063f;
        if (!x8.K0(str)) {
            this.f168929i.P(str);
        }
        this.f168929i.W(this.f168936s.f169059b);
        this.f168929i.X(0);
    }

    public final void S6() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f168926f = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("wallet_security_safety_insurance", false);
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("wallet_security_safety_insurance");
        this.f168931n = iconPreference;
        if (iconPreference != null) {
            iconPreference.O(R.string.kyy);
        }
        w2 w2Var = this.f168935r;
        if (w2Var == null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_safety_insurance", true);
            return;
        }
        M6(w2Var.f169088c, this.f168931n);
        this.f168931n.S(this.f168935r.f169086a);
        this.f168931n.P(this.f168935r.f169089d);
        this.f168931n.W(this.f168935r.f169087b);
        this.f168931n.X(0);
    }

    public final void T6() {
        if (this.f168934q == null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_wallet_lock", true);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168926f).m("wallet_security_wallet_lock", false);
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("wallet_security_wallet_lock");
        this.f168930m = iconPreference;
        M6(this.f168934q.f169100c, iconPreference);
        this.f168930m.S(this.f168934q.f169098a);
        this.f168930m.P(this.f168934q.f169101d);
        this.f168930m.W(this.f168934q.f169099b);
        this.f168930m.X(0);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f168926f = preferenceScreen;
        if (preferenceScreen != null) {
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).g(R.xml.f50495d5);
        }
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLETLOCK_CURRENT_JSON_TYPE_STRING_SYNC, "");
        if (x8.K0(str)) {
            return;
        }
        try {
            N6(new JSONObject(str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletSecuritySettingUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f168939v = getIntent().getIntExtra("wallet_lock_jsapi_scene", 0);
        WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
        wCPaySaftyClickReportStruct.f59182d = 11L;
        wCPaySaftyClickReportStruct.f59183e = 1L;
        wCPaySaftyClickReportStruct.f59184f = this.f168939v;
        wCPaySaftyClickReportStruct.k();
        initView();
        setBackBtn(new h2(this));
        if (eo.h.c(23)) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
            updataStatusBarIcon(oj.C());
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Map map = this.f168940w;
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).aa((String) entry.getKey(), (d30.l0) entry.getValue());
        }
        ((HashMap) map).clear();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if ("wallet_security_digital_certificate".equals(preference.f186190q)) {
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct.f59182d = 12L;
            wCPaySaftyClickReportStruct.f59183e = 1L;
            wCPaySaftyClickReportStruct.k();
            oq4.l.j(this, "wallet", ".pwd.ui.WalletDigitalCertUI", new Intent(), null);
            return true;
        }
        if ("wallet_security_pay_guard".equals(preference.f186190q)) {
            t2 t2Var = this.f168936s;
            if (t2Var == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSecuritySettingUI", "jump url %s ", t2Var.b());
            String strB = this.f168936s.b();
            Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strB);
            intent.putExtra("showShare", false);
            intent.putExtra("pay_channel", 1);
            intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            oq4.l.j(this, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
            return true;
        }
        if ("wallet_security_wallet_lock".equals(preference.f186190q)) {
            ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().l(this, new Intent());
            return true;
        }
        if (!"wallet_security_safety_insurance".equals(preference.f186190q)) {
            if ("balance_privacy_info".equals(preference.f186190q)) {
                if (this.f168937t == null) {
                    return true;
                }
                if (qy1.d.g().i("clicfg_open_wallet_entrance_switch_state_cpp_version_android", 0, true, true) == 1) {
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("WalletEntranceStateUseCase", ITransmitKvData.create(), new m2(this));
                } else {
                    oq4.l.h(this, "wallet", ".pwd.ui.WalletBalancePrivacyUI");
                }
                WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct2 = new WCPaySaftyClickReportStruct();
                wCPaySaftyClickReportStruct2.f59182d = 16L;
                wCPaySaftyClickReportStruct2.f59183e = 1L;
                wCPaySaftyClickReportStruct2.k();
            }
            return false;
        }
        if (this.f168935r == null) {
            return true;
        }
        WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct3 = new WCPaySaftyClickReportStruct();
        wCPaySaftyClickReportStruct3.f59182d = 15L;
        wCPaySaftyClickReportStruct3.f59183e = 1L;
        wCPaySaftyClickReportStruct3.k();
        if (this.f168935r.f169090e == 2) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213344i = 0;
            w2 w2Var = this.f168935r;
            jxVar.f213336a = w2Var.f169092g;
            jxVar.f213337b = w2Var.f169093h;
            startAppBrandUIFromOuterEvent.e();
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", this.f168935r.f169091f);
            intent2.getStringExtra("rawUrl");
            intent2.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(getContext(), intent2);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WalletSecuritySettingHeaderPref walletSecuritySettingHeaderPref = (WalletSecuritySettingHeaderPref) ((com.tencent.mm.ui.base.preference.h0) this.f168926f).h("wallet_security_basic_info");
        this.f168927g = walletSecuritySettingHeaderPref;
        if (walletSecuritySettingHeaderPref != null) {
            i2 i2Var = new i2(this);
            walletSecuritySettingHeaderPref.T = i2Var;
            TextView textView = walletSecuritySettingHeaderPref.N;
            if (textView != null) {
                textView.setOnClickListener(i2Var);
            }
            WalletSecuritySettingHeaderPref walletSecuritySettingHeaderPref2 = this.f168927g;
            j2 j2Var = new j2(this);
            walletSecuritySettingHeaderPref2.U = j2Var;
            ImageView imageView = walletSecuritySettingHeaderPref2.P;
            if (imageView != null) {
                imageView.setOnClickListener(j2Var);
            }
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.a(385, this);
        if (this.f168925e) {
            this.f168938u = tw4.e1.P(this, "", getString(R.string.f46576zq), false, false, null);
            this.f168925e = false;
        }
        boolean zA = ((cq2.a) ((fq2.a) rg0.j1.s(fq2.a.class))).a();
        i14.v vVarA = i14.u.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSecuritySettingUI", "getSecurityInfo isOpenTouchPay: %b", Boolean.valueOf(zA));
        rg0.j1.d().g(new xe4.q(false, zA, vVarA.f266270a, vVarA.f266271b));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        v2 v2Var;
        if (n1Var instanceof xe4.q) {
            JSONObject jSONObject = ((xe4.q) n1Var).f422932d;
            N6(jSONObject);
            if (jSONObject == null) {
                return;
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_HAD_SHOW_WALLET_SECURITY_TIPS_BOOLEAN;
            if (((Boolean) r2VarD.m(y2Var, Boolean.FALSE)).booleanValue()) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dialog_info");
            if (jSONObjectOptJSONObject == null) {
                v2Var = null;
            } else {
                v2Var = new v2();
                v2Var.f169079a = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                v2Var.f169080b = jSONObjectOptJSONObject.optString("wording");
                v2Var.f169081c = jSONObjectOptJSONObject.optString("logo");
                v2Var.f169082d = u2.a(jSONObjectOptJSONObject.optJSONObject("left_btn"));
                v2Var.f169083e = u2.a(jSONObjectOptJSONObject.optJSONObject("right_btn"));
            }
            if (v2Var != null) {
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                View viewInflate = LayoutInflater.from(this).inflate(R.layout.d8i, (ViewGroup) null, false);
                CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.f43886pr0);
                TextView textView = (TextView) viewInflate.findViewById(R.id.f43887pr1);
                cdnImageView.b(v2Var.f169081c, 0, 0, R.drawable.chz);
                textView.setText(v2Var.f169080b);
                aVar.B = true;
                aVar.A = false;
                aVar.L = viewInflate;
                aVar.f198315a = v2Var.f169079a;
                u2 u2Var = v2Var.f169083e;
                if (u2Var != null && !x8.K0(u2Var.f169070a)) {
                    aVar.f198338v = v2Var.f169083e.f169070a;
                    aVar.E = new k2(this, v2Var);
                    aVar.Z = true;
                }
                u2 u2Var2 = v2Var.f169082d;
                if (u2Var2 != null && !x8.K0(u2Var2.f169070a)) {
                    aVar.f198339w = v2Var.f169082d.f169070a;
                    aVar.F = new l2(this, v2Var);
                }
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.f50314wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.show();
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
            }
        }
    }
}
