package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.base.preference.HeadImgNewPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SummaryTextPreference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class SettingsPersonalInfoUI extends MMReportPreference implements ht4.x0 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f151194i = 0;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151195f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f151196g;

    /* renamed from: h, reason: collision with root package name */
    public int f151197h = -1;

    public final void M6(boolean z16) {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        if ((!((rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L) & 1) != 0)) && z16) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_finder_recent_like", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_finder_recent_like", true);
        }
    }

    public final void N6() {
        Intent intent = new Intent();
        intent.setClass(this, SettingsModifyPatSuffixUI.class);
        intent.putExtras(getIntent());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "goToSetPatSuffix", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "goToSetPatSuffix", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void O6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_mobile");
        if (preferenceH == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsPersonalInfoUI", "updateMobile Preference null", null);
            return;
        }
        String str = (String) rg0.j1.u().d().l(6, null);
        if (str == null || str.length() <= 0) {
            preferenceH.P(getString(R.string.ipy));
        } else {
            preferenceH.P(com.tencent.mm.ui.vf.a(str));
        }
    }

    public final void P6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_signature");
        String string = (String) rg0.j1.u().d().l(12291, null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string == null) {
            string = "";
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        if (string.length() <= 0) {
            string = getString(R.string.iy8);
        }
        ((w90.e) xVar).getClass();
        preferenceH.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
    }

    public final void Q6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_username");
        String strD = nt0.w1.d();
        String strS = nt0.w1.s();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            if (com.tencent.mm.storage.d3.y3(strS)) {
                preferenceH.P(getString(R.string.ium));
            } else {
                preferenceH.P(strS);
            }
            if (!com.tencent.mm.storage.d3.I3(nt0.w1.s()) && ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) == 0) {
                preferenceH.M(8);
            }
        } else {
            preferenceH.P(strD);
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) == 0) {
                preferenceH.M(8);
            }
        }
        if (com.tencent.mm.sdk.platformtools.i9.MeAvatarWeChatId.n()) {
            preferenceH.M(8);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != rg0.j1.u().d() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsPersonalInfoUI", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
            return;
        }
        Q6();
        O6();
        if (12291 == iO1) {
            P6();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50467cg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.o7j);
        rg0.j1.u().d().a(this);
        this.f151195f = getPreferenceScreen();
        setBackBtn(new uj(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.vfs.x1 x1VarM;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPersonalInfoUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i16 == 3 || i16 == 2 || i16 == 4) {
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new xj(this));
                return;
            }
            return;
        }
        if (i16 == 2) {
            if (intent == null) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("CropImageMode", 1);
            intent2.putExtra("CropImage_Filter", true);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            intent2.putExtra("CropImage_OutputPath", com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".crop", true, false));
            intent2.putExtra("CropImage_ImgPath", (String) null);
            intent2.putExtra("CropImage_from_scene", 3);
            ((com.tencent.mm.app.p7) hp3.g.b()).n(this, intent, intent2, py2.a.a(), 4, null);
            return;
        }
        if (i16 == 3) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
            if (strB == null) {
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("CropImageMode", 1);
            intent3.putExtra("CropImage_OutputPath", strB);
            intent3.putExtra("CropImage_ImgPath", strB);
            intent3.putExtra("CropImage_from_scene", 3);
            ((com.tencent.mm.app.p7) hp3.g.b()).m(this, intent3, 4);
            return;
        }
        if (i16 != 4) {
            return;
        }
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new yj(this));
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("CropImage_OutputPath");
        String strS = nt0.w1.s();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        Bitmap bitmapJ = com.tencent.mm.modelavatar.b1.da().j(strS);
        if (stringExtra == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsPersonalInfoUI", "crop picture failed", null);
            return;
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(stringExtra);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = com.tencent.mm.vfs.e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        long j16 = 0;
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPersonalInfoUI", "onActivityResult(CONTEXT_MENU_CROP_PICTURE)  file:%s, size:%d", stringExtra, Long.valueOf(j16));
        rt.k0 k0Var = (rt.k0) bv4.n0.c(rt.k0.class);
        AppCompatActivity context = getContext();
        ((com.tencent.mm.feature.avatar.k0) k0Var).getClass();
        new com.tencent.mm.modelavatar.w0(context, stringExtra, false).b(1, new zj(this, bitmapJ), true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getBooleanExtra("jumptoPat", false)) {
            N6();
        }
        nt0.na naVarA = nt0.na.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPersonalInfoUI", "[logRegionInfo] called country = %s, province = %s, city = %s,", naVarA.f314354g, naVarA.d(), naVarA.c());
        initView();
        if (getIntent().getBooleanExtra("intent_set_avatar", false)) {
            this.f151196g = getIntent().getBooleanExtra("KEnterFromBanner", false);
            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).ya(this);
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SettingsPersonalInfoUI)).sd(this, qq1.a.MyProfile);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (rg0.j1.a()) {
            rg0.j1.u().d().e(this);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws ClassNotFoundException {
        String str = preference.f186190q;
        boolean z16 = true;
        if (str.equals("settings_mobile")) {
            Intent intent = new Intent(this, (Class<?>) BindMContactIntroUI.class);
            intent.putExtra("key_upload_scene", 4);
            MMWizardActivity.O6(this, intent);
            return true;
        }
        if (str.equals("settings_district")) {
            ((com.tencent.mm.app.p7) hp3.g.b()).t(new Intent(), getContext());
            return true;
        }
        if (str.equals("settings_signature")) {
            Intent intent2 = new Intent(this, (Class<?>) EditSignatureUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_linkedin")) {
            Intent intent3 = new Intent(this, (Class<?>) BindLinkedInUI.class);
            intent3.putExtra("oversea_entry", true);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_sex")) {
            Intent intent4 = new Intent(this, (Class<?>) SelectSexUI.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent4);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_change_avatar")) {
            return ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).ya(this);
        }
        if (str.equals("settings_username")) {
            if (com.tencent.mm.sdk.platformtools.i9.MeAvatarWeChatId.n()) {
                return true;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(nt0.w1.d()) && com.tencent.mm.storage.d3.I3(nt0.w1.s()) && ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) == 0) {
                startActivity(SettingsCreateAliasUI.class);
                return true;
            }
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0) {
                Intent intent5 = new Intent(this, (Class<?>) SettingsAliasUI.class);
                intent5.putExtra("WizardRootClass", SettingsPersonalInfoUI.class.getCanonicalName());
                MMWizardActivity.O6(this, intent5);
            }
            return true;
        }
        if (str.equals("settings_name")) {
            Intent intent6 = new Intent();
            intent6.setClass(this, SettingsModifyNameUI.class);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent6);
            Collections.reverse(arrayList4);
            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "goTosetName", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList4.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "goTosetName", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_qrcode")) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11264, 2);
            if (v55.c1.f378898a.i(v55.y.RepairerConfig_Global_ColorfulQRCode_Int, 0) != 1 && !(!kotlin.jvm.internal.o.b(rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_QRCODE_OLD_STYLE_INT, -100), -100))) {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_colorful_qrcode_new_enable, 0) != 1) {
                    z16 = false;
                }
            }
            if (z16) {
                AppCompatActivity context = getContext();
                Intent intent7 = new Intent(this, (Class<?>) ColorfulSelfQRCodeUI.class);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(intent7);
                Collections.reverse(arrayList5);
                ie0.a.d(context, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList5.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                AppCompatActivity context2 = getContext();
                Intent intent8 = new Intent(this, (Class<?>) SelfQRCodeUI.class);
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(intent8);
                Collections.reverse(arrayList6);
                ie0.a.d(context2, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList6.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } else if (str.equals("settings_more_info")) {
            Intent intent9 = new Intent(this, (Class<?>) SettingsPersonalMoreUI.class);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(intent9);
            Collections.reverse(arrayList7);
            ie0.a.d(this, arrayList7.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList7.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            if (str.equals("settings_address")) {
                if (!com.tencent.mm.sdk.platformtools.i9.MeAvatarAddress.k(getContext(), null)) {
                    return true;
                }
                Intent intent10 = new Intent();
                intent10.putExtra("launch_from_webview", false);
                intent10.putExtra("enter_scene_address", 1);
                oq4.l.k(getContext(), "address", ".ui.WalletSelectAddrUI", intent10, true);
                return true;
            }
            if (str.equals("settings_invoice")) {
                if (!com.tencent.mm.sdk.platformtools.i9.MeAvatarInvoiceTitle.k(getContext(), null)) {
                    return true;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14199, 1);
                Intent intent11 = new Intent();
                intent11.putExtra("launch_from_webview", false);
                oq4.l.k(getContext(), "address", ".ui.InvoiceListUI", intent11, true);
                return true;
            }
            if (str.equals("settings_pat")) {
                N6();
            } else if (str.equals("settings_wecoin")) {
                if (((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).c()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21650, 0);
                    Intent intent12 = new Intent();
                    intent12.putExtra("launch_from_webview", false);
                    oq4.l.k(getContext(), "wallet", ".wecoin.ui.WeCoinRechargeView", intent12, true);
                } else {
                    yp3.k0.b(this, 8L, true, new wj(this));
                }
            } else if (str.equals("settings_finder_recent_like")) {
                String str2 = (String) rg0.j1.u().d().l(4, null);
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    str2 = "";
                }
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                v52.p3.f378610a.a(this, nt0.w1.s(), str2, 92);
            } else if (str.equals("settings_notification_ringtone")) {
                ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).getClass();
                tl3.u.f365573f.b(this, 7);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        String str;
        String str2;
        Q6();
        O6();
        HeadImgNewPreference headImgNewPreference = (HeadImgNewPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_change_avatar");
        headImgNewPreference.T(nt0.w1.s());
        headImgNewPreference.R = new vj(this);
        String str3 = (String) rg0.j1.u().d().l(4, null);
        if (str3 != null && str3.length() > 0) {
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_name");
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            preferenceH.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str3));
        }
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_pat");
        if (((ce3.r) bv4.n0.c(ce3.r.class)).ga()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_pat", false);
            String str4 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAT_SUFFIX_STRING_SYNC, null);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            preferenceH2.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str4));
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_pat", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_address", com.tencent.mm.sdk.platformtools.i9.MeAvatarAddress.h());
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_finder_recent_like", true);
        } else {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            com.tencent.mm.plugin.finder.assist.v7 v7Var = new com.tencent.mm.plugin.finder.assist.v7(new ak(this));
            Integer num = (Integer) com.tencent.mm.plugin.finder.assist.u7.f97110a.get(1);
            if (num == null) {
                num = 0;
            }
            if (nt0.kc.e() - num.intValue() > com.tencent.mm.plugin.finder.assist.u7.f97111b) {
                new g32.k1(ph5.b0.c(1)).j().K(new com.tencent.mm.plugin.finder.assist.t7(null, 1, v7Var));
            }
            M6(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SHOW_FINDER_RECENT_LIKE_INT_SYNC, 0) == 1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_invoice", com.tencent.mm.sdk.platformtools.i9.MeAvatarInvoiceTitle.h());
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        SummaryTextPreference summaryTextPreference = (SummaryTextPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_wecoin");
        ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_wecoin", zIsTeenMode);
        if (!zIsTeenMode) {
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
            long jLongValue = Long.valueOf(ff4.h.i()).longValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPersonalInfoUI", "updateWeCoinEntry balance catch: %s", Long.valueOf(jLongValue));
            if (jLongValue > 0) {
                str2 = jLongValue + " " + getString(R.string.j1_);
            } else {
                str2 = "";
            }
            summaryTextPreference.L = "fonts/WeChatSansSS-Regular.ttf";
            summaryTextPreference.P(str2);
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).b(new bk(this, summaryTextPreference, str2));
        }
        Preference preferenceH3 = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_notification_ringtone");
        ((p80.q0) ((q80.w0) bv4.n0.c(q80.w0.class))).getClass();
        cm3.i iVarI = tl3.i0.i("");
        if (iVarI == null || (str = iVarI.f25284i) == null) {
            str = "";
        }
        preferenceH3.P(str);
        this.f151197h = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12290, null), 0);
        Preference preferenceH4 = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_sex");
        int i16 = this.f151197h;
        if (i16 == 1) {
            preferenceH4.P(getString(R.string.j1n));
        } else if (i16 == 2) {
            preferenceH4.P(getString(R.string.j1m));
        }
        nt0.na naVarA = nt0.na.a();
        String strD = naVarA.d();
        if (strD == null) {
            strD = "";
        }
        String strC = naVarA.c();
        String str5 = strC != null ? strC : "";
        ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_district").P(((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).ma(strD) + " " + str5);
        P6();
        boolean z16 = (nt0.w1.o() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0;
        String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("LinkedinPluginClose");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.K0(strD2) || com.tencent.mm.sdk.platformtools.x8.O(strD2, 0) == 0;
        boolean z18 = !com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().l(286721, null));
        if (z16 && z17 && z18) {
            Preference preferenceH5 = ((com.tencent.mm.ui.base.preference.h0) this.f151195f).h("settings_linkedin");
            if ((nt0.w1.q() & 4194304) == 0) {
                preferenceH5.P(getString(R.string.iru));
            } else {
                preferenceH5.P(getString(R.string.irv));
            }
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f151195f).m("settings_linkedin", true);
        }
        super.onResume();
    }
}
