package com.tencent.mm.plugin.voiceprint.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import nt0.l8;
import nt0.n8;
import nt0.w1;

/* loaded from: classes.dex */
public class SettingsVoicePrintUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f166129m = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f166130e;

    /* renamed from: g, reason: collision with root package name */
    public VoiceHeaderPreference f166132g;

    /* renamed from: h, reason: collision with root package name */
    public View f166133h;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f166131f = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f166134i = false;

    public final void M6() throws ClassNotFoundException {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11390, 3);
        Intent intent = new Intent();
        intent.setClass(this, VoiceCreateUI.class);
        intent.putExtra("kscene_type", 71);
        intent.putExtra("createVoicePrint", true);
        startActivityForResult(intent, 1);
        this.f166134i = false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50473cl;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int iO1 = x8.o1(n8.b().q().l(40, 0), 0);
        m2.j("MicroMsg.VoiceSettingsUI", "plugSwitch " + iO1 + " " + (iO1 & 131072), null);
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f166130e = preferenceScreen;
        this.f166132g = (VoiceHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("settings_voiceprint_header");
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f166130e).h("settings_voiceprint_title")).Z(true);
        ((com.tencent.mm.ui.base.preference.h0) this.f166130e).notifyDataSetChanged();
        ProgressDialog progressDialog = this.f166131f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f166131f.dismiss();
        }
        this.f166131f = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new j(this));
        n8.e().g(new xc4.p(0));
        ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_title", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_unlock", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_reset", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_create", true);
        setBackBtn(new k(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1 || intent == null) {
            return;
        }
        this.f166134i = intent.getBooleanExtra("KIsCreateSuccess", false);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.j0s);
        n8.e().a(615, this);
        this.f166133h = findViewById(R.id.jlv);
        initView();
        this.f166133h.setBackgroundResource(R.color.aaw);
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_VOICEPRINT_MORE_TAB_DOT_SHOW_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        r2VarQ.x(y2Var, bool);
        n8.b().q().x(y2.USERFINO_VOICEPRINT_SETTING_DOT_SHOW_BOOLEAN, bool);
        n8.b().q().x(y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_DOT_SHOW_BOOLEAN, bool);
        n8.b().q().x(y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_NEW_SHOW_BOOLEAN, bool);
        m2.j("MicroMsg.VoiceSettingsUI", "unset all voiceprint config", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(615, this);
        ProgressDialog progressDialog = this.f166131f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws ClassNotFoundException {
        String str = preference.f186190q;
        Intent intent = new Intent();
        if (str.equals("settings_voiceprint_title")) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_voiceprint_title");
            checkBoxPreference.V();
            ProgressDialog progressDialog = this.f166131f;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f166131f.dismiss();
            }
            this.f166131f = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new l(this));
            if (checkBoxPreference.V()) {
                n8.e().g(new xc4.p(1));
            } else {
                n8.e().g(new xc4.p(2));
            }
            return true;
        }
        if (!str.equals("settings_voiceprint_unlock")) {
            if (!str.equals("settings_voiceprint_reset")) {
                return false;
            }
            intent.setClass(this, VoiceCreateUI.class);
            intent.putExtra("KvoicePrintReset", true);
            intent.putExtra("kscene_type", 73);
            startActivityForResult(intent, 1);
            return true;
        }
        intent.setClass(this, VoiceUnLockUI.class);
        intent.putExtra("kscene_type", 73);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/SettingsVoicePrintUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/voiceprint/ui/SettingsVoicePrintUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws ClassNotFoundException {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.VoiceSettingsUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.VoiceSettingsUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 80) {
            return;
        }
        if (iArr[0] == 0) {
            M6();
        } else {
            tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new n(this), new o(this));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f166134i) {
            this.f166134i = false;
            ProgressDialog progressDialog = this.f166131f;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f166131f.dismiss();
            }
            this.f166131f = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new i(this));
            n8.e().g(new xc4.p(1));
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        n1Var.getType();
        if (i16 != 0 && i17 != 0) {
            ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_unlock", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_reset", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_create", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_title", false);
            ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f166130e).h("settings_voiceprint_title")).Z(false);
            this.f166132g.V(getString(R.string.k_e), "");
            ((com.tencent.mm.ui.base.preference.h0) this.f166130e).notifyDataSetChanged();
            ProgressDialog progressDialog = this.f166131f;
            if (progressDialog != null) {
                progressDialog.dismiss();
                return;
            }
            return;
        }
        if (n1Var.getType() == 615) {
            xc4.p pVar = (xc4.p) n1Var;
            if (pVar.f422442f == 1) {
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_unlock", false);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).notifyDataSetChanged();
                int iP = w1.p();
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f166130e).h("settings_voiceprint_title");
                if (pVar.f422443g > 0) {
                    checkBoxPreference.Z(true);
                    ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_reset", false);
                    ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_unlock", false);
                    i18 = iP | 131072;
                    this.f166132g.V(getString(R.string.k_g), "");
                } else {
                    checkBoxPreference.Z(false);
                    ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_reset", true);
                    ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_unlock", true);
                    i18 = iP & (-131073);
                    this.f166132g.V(getString(R.string.k_e), "");
                }
                m2.j("MicroMsg.VoiceSettingsUI", "scene end plugSwitch %d", Integer.valueOf(i18));
                l8.f314322c.d("last_login_use_voice", i18 + "");
                n8.b().q().w(40, Integer.valueOf(i18));
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_create", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_title", false);
                this.f166132g.T(null);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).notifyDataSetChanged();
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11390, 2);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_unlock", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_reset", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_create", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).m("settings_voiceprint_title", true);
                this.f166132g.V(getString(R.string.k_i), getString(R.string.k_h));
                this.f166132g.T(new m(this));
                ((com.tencent.mm.ui.base.preference.h0) this.f166130e).notifyDataSetChanged();
            }
        }
        ProgressDialog progressDialog2 = this.f166131f;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
