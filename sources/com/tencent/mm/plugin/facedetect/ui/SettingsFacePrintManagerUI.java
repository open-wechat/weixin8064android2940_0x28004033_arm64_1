package com.tencent.mm.plugin.facedetect.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.h;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import jz1.w;
import nt0.l8;
import nt0.w1;
import nz1.c0;
import nz1.d0;
import nz1.e0;
import nz1.f0;
import rg0.j1;
import tw4.e1;

/* loaded from: classes.dex */
public class SettingsFacePrintManagerUI extends MMPreference implements u0 {

    /* renamed from: m */
    public static final /* synthetic */ int f94555m = 0;

    /* renamed from: e */
    public r f94556e;

    /* renamed from: g */
    public FaceHeaderPreference f94558g;

    /* renamed from: h */
    public View f94559h;

    /* renamed from: f */
    public ProgressDialog f94557f = null;

    /* renamed from: i */
    public boolean f94560i = false;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.by;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int iO1 = x8.o1(j1.u().d().l(40, 0), 0);
        m2.j("MicroMsg.FaceSettingsManagerUI", "plugSwitch " + iO1 + " " + (iO1 & 4194304), null);
        r preferenceScreen = getPreferenceScreen();
        this.f94556e = preferenceScreen;
        this.f94558g = (FaceHeaderPreference) ((h0) preferenceScreen).h("settings_faceprint_header");
        ((CheckBoxPreference) ((h0) this.f94556e).h("settings_faceprint_title")).Z(true);
        ((h0) this.f94556e).notifyDataSetChanged();
        ProgressDialog progressDialog = this.f94557f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f94557f.dismiss();
        }
        this.f94557f = e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new d0(this));
        j1.d().g(new w(3));
        ((h0) this.f94556e).m("settings_faceprint_create", true);
        ((h0) this.f94556e).m("settings_faceeprint_reset", true);
        ((h0) this.f94556e).m("settings_faceprint_unlock", true);
        setBackBtn(new e0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            if (intent != null && intent.getIntExtra("err_code", 10) == 0) {
                this.f94560i = true;
            }
            m2.j("MicroMsg.FaceSettingsManagerUI", "hy: is reg ok: %b", Boolean.valueOf(this.f94560i));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.c7_);
        j1.d().a(h.CTRL_INDEX, this);
        this.f94559h = findViewById(R.id.jlv);
        initView();
        this.f94559h.setBackgroundResource(R.color.aaw);
        s0.b(this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(h.CTRL_INDEX, this);
        ProgressDialog progressDialog = this.f94557f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) throws ClassNotFoundException {
        String str = preference.f186190q;
        Intent intent = new Intent();
        if (str.equals("settings_faceprint_title")) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) rVar).h("settings_faceprint_title");
            checkBoxPreference.V();
            ProgressDialog progressDialog = this.f94557f;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f94557f.dismiss();
            }
            this.f94557f = e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new f0(this));
            if (checkBoxPreference.V()) {
                j1.d().g(new w(1));
            } else {
                j1.d().g(new w(2));
            }
            return true;
        }
        if (!str.equals("settings_faceprint_unlock")) {
            if (!str.equals("settings_faceeprint_reset")) {
                return false;
            }
            intent.setClass(this, FaceDetectUI.class);
            intent.putExtra("k_need_signature", true);
            intent.putExtra("k_user_name", w1.c());
            intent.putExtra("k_purpose", 1);
            startActivityForResult(intent, 1);
            return true;
        }
        intent.setClass(this, FaceDetectUI.class);
        intent.putExtra("k_need_signature", true);
        intent.putExtra("k_user_name", w1.c());
        intent.putExtra("k_purpose", 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/ui/SettingsFacePrintManagerUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/facedetect/ui/SettingsFacePrintManagerUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.FaceSettingsManagerUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.FaceSettingsManagerUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 23) {
            return;
        }
        if (iArr[0] == 0 && iArr[1] == 0) {
            return;
        }
        m2.s("MicroMsg.FaceSettingsManagerUI", "hy: permission not granted", null);
        finish();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f94560i) {
            this.f94560i = false;
            ProgressDialog progressDialog = this.f94557f;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f94557f.dismiss();
            }
            this.f94557f = e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new c0(this));
            j1.d().g(new w(1));
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        n1Var.getType();
        if (i16 != 0 && i17 != 0) {
            ((h0) this.f94556e).m("settings_faceprint_create", true);
            ((h0) this.f94556e).m("settings_faceprint_unlock", true);
            ((h0) this.f94556e).m("settings_faceeprint_reset", true);
            ((CheckBoxPreference) ((h0) this.f94556e).h("settings_faceprint_title")).Z(false);
            this.f94558g.S(getString(R.string.iqz));
            ((h0) this.f94556e).notifyDataSetChanged();
            ProgressDialog progressDialog = this.f94557f;
            if (progressDialog != null) {
                progressDialog.dismiss();
                return;
            }
            return;
        }
        if (n1Var.getType() == 938) {
            w wVar = (w) n1Var;
            if (wVar.f284883f) {
                ((h0) this.f94556e).m("settings_faceprint_unlock", false);
                ((h0) this.f94556e).notifyDataSetChanged();
                int iP = w1.p();
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) this.f94556e).h("settings_faceprint_title");
                if (wVar.f284884g) {
                    checkBoxPreference.Z(true);
                    ((h0) this.f94556e).m("settings_faceeprint_reset", false);
                    ((h0) this.f94556e).m("settings_faceprint_unlock", false);
                    i18 = iP | 4194304;
                    this.f94558g.V(getString(R.string.ir0), "");
                } else {
                    checkBoxPreference.Z(false);
                    ((h0) this.f94556e).m("settings_faceeprint_reset", true);
                    ((h0) this.f94556e).m("settings_faceprint_unlock", true);
                    i18 = iP & (-4194305);
                    this.f94558g.V(getString(R.string.iqz), "");
                }
                m2.j("MicroMsg.FaceSettingsManagerUI", "scene end plugSwitch %d", Integer.valueOf(i18));
                l8.f314322c.d("last_login_use_voice", i18 + "");
                j1.u().d().w(40, Integer.valueOf(i18));
                ((h0) this.f94556e).m("settings_faceprint_create", true);
                ((h0) this.f94556e).m("settings_faceprint_title", false);
                this.f94558g.T(null);
                ((h0) this.f94556e).notifyDataSetChanged();
            } else {
                g0.INSTANCE.c(11390, 2);
                ((h0) this.f94556e).m("settings_faceprint_create", true);
                ((h0) this.f94556e).m("settings_faceprint_title", true);
                ((h0) this.f94556e).m("settings_faceprint_unlock", true);
                ((h0) this.f94556e).m("settings_faceeprint_reset", true);
                this.f94558g.S(getString(R.string.iqv));
                this.f94558g.T(new nz1.g0(this));
                ((h0) this.f94556e).notifyDataSetChanged();
            }
        }
        ProgressDialog progressDialog2 = this.f94557f;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
