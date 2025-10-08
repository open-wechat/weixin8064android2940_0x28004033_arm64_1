package com.tencent.mm.plugin.setting.ui.setting;

import android.content.ComponentName;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class SettingsAboutSystemUI extends MMReportPreference {

    /* renamed from: n */
    public static final /* synthetic */ int f150887n = 0;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f150888f;

    /* renamed from: g */
    public boolean f150889g = false;

    /* renamed from: h */
    public int f150890h;

    /* renamed from: i */
    public int f150891i;

    /* renamed from: m */
    public boolean f150892m;

    public SettingsAboutSystemUI() {
        new CancellationSignal();
        this.f150890h = -1;
        this.f150891i = -1;
        this.f150892m = false;
    }

    public static boolean N6() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.mmvoip_multipath_switch, false);
    }

    public final void M6(LinearLayout linearLayout, int i16, int i17, boolean z16, View.OnClickListener onClickListener) {
        TextView textView = (TextView) View.inflate(getContext(), R.layout.cbx, null);
        textView.setText(i16);
        textView.setTag(Integer.valueOf(i17));
        linearLayout.addView(textView);
        textView.setOnClickListener(onClickListener);
        if (z16) {
            textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
        }
    }

    public final void O6(boolean z16) {
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150888f).h("settings_nfc_switch");
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putBoolean("settings_nfc_switch", z16).commit();
        checkBoxPreference.W(z16);
        ((com.tencent.mm.ui.base.preference.h0) this.f150888f).notifyDataSetChanged();
    }

    public final void P6(boolean z16) {
        if (z16) {
            getPackageManager().setComponentEnabledSetting(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI"), 1, 1);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NFC_OPEN_SWITCH_INT_SYNC, 1);
        } else {
            getPackageManager().setComponentEnabledSetting(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI"), 2, 1);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NFC_OPEN_SWITCH_INT_SYNC, 2);
        }
    }

    public final boolean Q6() {
        Intent intent = new Intent(this, (Class<?>) SettingsFontUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetTextSize", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetTextSize", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    public final void R6() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SilentDownloadApkAtWiFi"), 0) != 0;
        if ((com.tencent.mm.sdk.platformtools.a0.f181946a & 1) != 0) {
            z16 = true;
        }
        if (z16) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150888f).m("settings_silence_update_mode", true);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150888f).m("settings_silence_update_mode", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f150888f).h("settings_silence_update_mode").P(getString((((Integer) rg0.j1.u().d().l(7, 0)).intValue() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0 ? R.string.iya : R.string.iy_));
        ((com.tencent.mm.ui.base.preference.h0) this.f150888f).notifyDataSetChanged();
    }

    public final void S6() {
        int iO = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SIGHTAutoLoadNetwork"), 1);
        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(327686, null), iO);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutSystemUI", "auto getSightViewSummary %d, %d", Integer.valueOf(iO), Integer.valueOf(iJ1));
        if (this.f150890h == -1) {
            this.f150890h = iJ1;
        }
        this.f150891i = iJ1;
        int i16 = 3 == iJ1 ? R.string.iyn : 2 == iJ1 ? R.string.iyp : R.string.iym;
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f150888f).h("settings_sns_sight_auto_download");
        if (preferenceH != null && i16 != 0) {
            preferenceH.P(getString(i16));
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150888f).notifyDataSetChanged();
    }

    public final void T6() {
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150888f).h("settings_plugins");
        jc3.i.ga().k(normalIconNewTipPreference);
        normalIconNewTipPreference.r0(this.f150888f);
        normalIconNewTipPreference.m0();
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB = ke0.a.g().b(262158, 266266);
        boolean zE = jc3.i.da().e(1);
        if (normalIconNewTipPreference.j(zB || zE)) {
            return;
        }
        normalIconNewTipPreference.g0(8);
        normalIconNewTipPreference.U = "";
        normalIconNewTipPreference.V = -1;
        if (zB || zE) {
            normalIconNewTipPreference.i0(0);
            normalIconNewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, true);
        } else {
            normalIconNewTipPreference.i0(8);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150888f).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.ci;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            r4 = this;
            r0 = 2131775616(0x7f105080, float:1.9182681E38)
            r4.setMMTitle(r0)
            com.tencent.mm.ui.base.preference.r r0 = r4.getPreferenceScreen()
            r4.f150888f = r0
            com.tencent.mm.plugin.setting.ui.setting.o6 r0 = new com.tencent.mm.plugin.setting.ui.setting.o6
            r0.<init>(r4)
            r4.setBackBtn(r0)
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            boolean r1 = tw4.f.e()
            r2 = 1
            r1 = r1 ^ r2
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            java.lang.String r3 = "settings_swipeback_mode"
            r0.m(r3, r1)
            java.lang.String r0 = "backup"
            oq4.l.g(r0)
            r4.T6()
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            java.lang.String r1 = "settings_traffic_statistic"
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r1, r2)
            boolean r0 = N6()
            java.lang.String r1 = "settings_take_photo"
            if (r0 == 0) goto L58
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r1)
            if (r0 == 0) goto L70
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r1)
            r1 = 2131776006(0x7f105206, float:1.9183472E38)
            r0.R(r1)
            goto L70
        L58:
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r1)
            if (r0 == 0) goto L70
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r1)
            r1 = 2131776005(0x7f105205, float:1.918347E38)
            r0.R(r1)
        L70:
            boolean r0 = yy0.o1.f440449a
            java.lang.String r0 = android.os.Build.BRAND
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 != 0) goto L98
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "meizu"
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto L90
            java.lang.String r1 = "smartisan"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L98
        L90:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 > r1) goto L98
            r0 = r2
            goto L99
        L98:
            r0 = 0
        L99:
            if (r0 != 0) goto La3
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = com.tencent.mm.ui.oj.G()
            if (r0 != 0) goto Lb7
        La3:
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            java.lang.String r1 = "settings_dark"
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r1, r2)
            com.tencent.mm.ui.base.preference.r r0 = r4.f150888f
            java.lang.String r1 = "small_divider"
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r1, r2)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsAboutSystemUI.initView():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f150889g = false;
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f150892m) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(this.f150891i);
            objArr[1] = Boolean.valueOf(this.f150890h == this.f150891i);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutSystemUI", "kvstat, autodownload sight change: %d, %b", objArr);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[3];
            objArr2[0] = 1;
            objArr2[1] = Integer.valueOf(this.f150891i);
            objArr2[2] = Boolean.valueOf(this.f150890h == this.f150891i);
            g0Var.c(11437, objArr2);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("settings_landscape_mode")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutSystemUI", "set ScreenOrientation\uff0cnow is \uff1a %s", Boolean.valueOf(getDefaultSharedPreferences().getBoolean("settings_landscape_mode", false)));
            if (getDefaultSharedPreferences().getBoolean("settings_landscape_mode", false)) {
                com.tencent.mm.ui.vd.c(1);
                setRequestedOrientation(-1);
            } else {
                com.tencent.mm.ui.vd.c(0);
                setRequestedOrientation(1);
            }
            return true;
        }
        if (str.equals("settings_voicerecorder_mode")) {
            if (!getDefaultSharedPreferences().getBoolean("settings_voicerecorder_mode", vn.v1.f384935c.f384717i != 1)) {
                tw4.e1.n(getContext(), R.string.j16, R.string.yv, new u6(this), new v6(this));
            }
            return true;
        }
        if (str.equals("settings_nfc_switch")) {
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
            if (defaultAdapter == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutSystemUI", "lo-nfc-goTosetNfcSwitch phone not suppot nfc", null);
            } else {
                int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_NFC_OPEN_SWITCH_INT_SYNC, 0)).intValue();
                int iIntValue2 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_NFC_OPEN_DEFAULT_SWITCH_INT_SYNC, 0)).intValue();
                if ((iIntValue == 2 || (iIntValue == 0 && iIntValue2 != 1)) && !defaultAdapter.isEnabled() && getDefaultSharedPreferences().getBoolean("settings_nfc_switch", false)) {
                    O6(false);
                    tw4.e1.z(getContext(), getString(R.string.h9c), "", getString(R.string.h9d), getString(R.string.sg), new s6(this), new t6(this));
                } else {
                    P6(getDefaultSharedPreferences().getBoolean("settings_nfc_switch", false));
                }
            }
            return true;
        }
        if (str.equals("settings_voice_play_mode")) {
            rg0.j1.u().d().w(26, Boolean.valueOf(!((Boolean) rg0.j1.u().d().l(26, Boolean.FALSE)).booleanValue()));
            return true;
        }
        if (str.equals("settings_enter_button_send")) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150888f).h("settings_enter_button_send");
            if (checkBoxPreference != null) {
                rg0.j1.u().d().w(66832, Boolean.valueOf(checkBoxPreference.V()));
            }
            return true;
        }
        if (str.equals("settings_sns_sight_auto_download")) {
            AppCompatActivity context = getContext();
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198339w = c05.b.a(context).getString(R.string.sg);
            aVar.f198315a = c05.b.a(context).getString(R.string.iyo);
            View viewInflate = View.inflate(getContext(), R.layout.bxx, null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.nua);
            int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(327686, null), com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SIGHTAutoLoadNetwork"), 1));
            View.OnClickListener z6Var = new z6(this, linearLayout, iJ1);
            M6(linearLayout, R.string.iym, 1, 1 == iJ1, z6Var);
            M6(linearLayout, R.string.iyp, 2, 2 == iJ1, z6Var);
            M6(linearLayout, R.string.iyn, 3, 3 == iJ1, z6Var);
            aVar.L = viewInflate;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            linearLayout.setTag(g0Var);
            g0Var.show();
            addDialog(g0Var);
            this.f150892m = true;
            return true;
        }
        if (str.equals("settings_silence_update_mode")) {
            AppCompatActivity context2 = getContext();
            com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
            aVar2.f198339w = c05.b.a(context2).getString(R.string.sg);
            aVar2.f198315a = c05.b.a(context2).getString(R.string.iy9);
            View viewInflate2 = View.inflate(getContext(), R.layout.bxx, null);
            LinearLayout linearLayout2 = (LinearLayout) viewInflate2.findViewById(R.id.nua);
            View.OnClickListener x6Var = new x6(this, linearLayout2);
            boolean z16 = (((Integer) rg0.j1.u().d().l(7, 0)).intValue() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0;
            M6(linearLayout2, R.string.iya, 0, z16, x6Var);
            M6(linearLayout2, R.string.iy_, 1, !z16, x6Var);
            aVar2.L = viewInflate2;
            com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context2, R.style.wd);
            g0Var2.e(aVar2);
            com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar2.f198329m;
            if (a0Var2 != null) {
                a0Var2.a(g0Var2.f198412r);
            }
            linearLayout2.setTag(g0Var2);
            g0Var2.show();
            addDialog(g0Var2);
            return true;
        }
        if (str.equals("settings_language")) {
            Intent intent = new Intent(getContext(), (Class<?>) SettingsLanguageUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetLanguage", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetLanguage", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_translate_language_introduce")) {
            Intent intent2 = new Intent(getContext(), (Class<?>) SettingsTranslateLanguageIntroduceUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToSetTranslateLanguageIntroduce", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToSetTranslateLanguageIntroduce", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_text_size")) {
            Q6();
            return true;
        }
        if (str.equals("settings_chatting_bg")) {
            Intent intent3 = new Intent();
            intent3.setClass(this, SettingsChattingBackgroundUI.class);
            AppCompatActivity context3 = getContext();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetChattingBackground", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context3, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetChattingBackground", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_manage_findmoreui")) {
            Intent intent4 = new Intent();
            intent4.setClass(this, SettingsManageFindMoreV2UI.class);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent4);
            Collections.reverse(arrayList4);
            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToManageFindMoreUI", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList4.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToManageFindMoreUI", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_plugins")) {
            jc3.i.ga().a(32);
            Intent intent5 = new Intent();
            intent5.setClass(this, SettingsPluginsUI.class);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(intent5);
            Collections.reverse(arrayList5);
            ie0.a.d(this, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetPlugins", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList5.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetPlugins", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().h(262158, 266266);
            return true;
        }
        if (!str.equals("settings_reset")) {
            if (str.equals("settings_emoji_manager")) {
                Intent intent6 = new Intent();
                intent6.putExtra(String.valueOf(10931), 2);
                oq4.l.j(getContext(), "emoji", ".ui.EmojiMineUI", intent6, null);
                return true;
            }
            if (str.equals("settngs_clean")) {
                if (rg0.j1.u().l()) {
                    oq4.l.j(getContext(), "clean", ".ui.CleanUI", new Intent().putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1), null);
                } else {
                    tw4.u7.k(getContext(), null);
                }
                return true;
            }
            if (str.equals("settings_traffic_statistic")) {
                Intent intent7 = new Intent(this, (Class<?>) SettingsNetStatUI.class);
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(intent7);
                Collections.reverse(arrayList6);
                ie0.a.d(this, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToSetTrafficStatistic", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList6.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToSetTrafficStatistic", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            }
            if (str.equals("settings_text_size")) {
                Q6();
                return true;
            }
            if (str.equals("settings_swipeback_mode")) {
                CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) preference;
                boolean zA = p002do.a.a();
                tw4.e1.t(getContext(), getString(!zA ? R.string.iyu : R.string.iyt), null, new q6(this), new r6(this, checkBoxPreference2, zA));
                return true;
            }
            if (str.equals("settings_take_photo")) {
                Intent intent8 = new Intent(this, (Class<?>) SettingsAboutCamera.class);
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(intent8);
                Collections.reverse(arrayList7);
                ie0.a.d(this, arrayList7.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList7.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (str.equalsIgnoreCase("settngs_matrix_trace")) {
                if (!pg.d.c()) {
                    co.a.makeText(this, "Matrix is never installed", 0).show();
                    return false;
                }
            } else if (str.equals("settings_dark")) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_red_dot", false);
                Intent intent9 = new Intent(this, (Class<?>) SettingDarkMode.class);
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(intent9);
                Collections.reverse(arrayList8);
                ie0.a.d(this, arrayList8.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetDarkMode", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList8.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goTosetDarkMode", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (str.equals("settings_music_and_audio")) {
                Intent intent10 = new Intent(this, (Class<?>) SettingsMusicUI.class);
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(intent10);
                Collections.reverse(arrayList9);
                ie0.a.d(this, arrayList9.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToSettingMusic", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList9.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI", "goToSettingMusic", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsAboutSystemUI.onResume():void");
    }
}
