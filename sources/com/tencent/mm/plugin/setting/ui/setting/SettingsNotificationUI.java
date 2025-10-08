package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.container.MMCommonActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.pw2;

/* loaded from: classes9.dex */
public class SettingsNotificationUI extends MMReportPreference {

    /* renamed from: n */
    public static final /* synthetic */ int f151182n = 0;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f151183f;

    /* renamed from: g */
    public boolean f151184g = false;

    /* renamed from: h */
    public boolean f151185h = false;

    /* renamed from: i */
    public int f151186i;

    /* renamed from: m */
    public final HashMap f151187m;

    public SettingsNotificationUI() {
        new Rect();
        this.f151187m = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        if (qt4.d.f340153d.booleanValue() == false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6(pp4.g0 r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI.M6(pp4.g0, java.lang.String):void");
    }

    public final void N6(String str) {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151183f).h(str);
        int iL = ho.b.l();
        String string = getString(R.string.vs);
        switch (iL) {
            case -1:
            case 0:
                string = getString(R.string.vs);
                break;
            case 1:
                string = getString(R.string.ik2);
                break;
            case 2:
                string = getString(R.string.ik8);
                break;
            case 3:
                string = getString(R.string.ik7);
                break;
            case 4:
                string = getString(R.string.ik5);
                break;
            case 5:
                string = getString(R.string.ik3);
                break;
            case 6:
                string = getString(R.string.ik4);
                break;
            case 7:
                string = getString(R.string.ik6);
                break;
        }
        preferenceH.P(string);
    }

    public final void O6(boolean z16, long j16, int i16) {
        if (z16) {
            this.f151186i = (int) (j16 | this.f151186i);
        } else {
            this.f151186i = (int) ((~j16) & this.f151186i);
        }
        this.f151187m.put(Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.cd;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x031c  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI.initView():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151186i = nt0.w1.q();
        nt0.w1.o();
        ho.b.m();
        wp3.c.f394251d.a();
        mp3.e eVar = mp3.e.f306153a;
        if (wp3.c.f394256i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationReporter", "reportNotificationMainPage", null);
            Map map = mp3.e.f306154b;
            ((LinkedHashMap) map).clear();
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            if (vVar != null) {
                ((kq1.a) vVar).qc(50237, "page_in", map, 33328);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationReporter", "reportNotificationMainPage isEnableReportSettingsNotification: false", null);
        }
        setMMTitle(R.string.o7h);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nt0.k8.a(3);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.u().d().w(7, Integer.valueOf(this.f151186i));
        HashMap map = this.f151187m;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iIntValue;
            pw2Var.f407715e = iIntValue2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        map.clear();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws Throwable {
        String str = preference.f186190q;
        if (str.equals("settings_sns_notify")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151183f).m("settings_sns_notify", true);
            return true;
        }
        if (str.equals("settings_notification_finder")) {
            boolean zV = ((CheckBoxPreference) preference).V();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationUI", "settings_notification_finder isEnable=%s", Boolean.valueOf(zV));
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().T(zV);
        } else if (str.equals("settings_notification_finder_live")) {
            boolean zV2 = ((CheckBoxPreference) preference).V();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationUI", "settings_notification_finder_live isEnable=%s", Boolean.valueOf(zV2));
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().x0(zV2);
        } else if (str.equals("settings_notification_finder_nearby")) {
            boolean zV3 = ((CheckBoxPreference) preference).V();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNotificationUI", "settings_notification_finder_nearby isEnable=%s", Boolean.valueOf(zV3));
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().K(zV3);
            if (zV3) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22479, Long.valueOf(nt0.kc.c()), 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22479, Long.valueOf(nt0.kc.c()), 0);
            }
        } else {
            if (str.equals("settings_voip_notification_both_shake_and_sound")) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
                boolean zV4 = checkBoxPreference.V();
                ho.l.j(zV4);
                ho.l.m(zV4);
                initView();
                com.tencent.mm.sdk.platformtools.x8.L1(this, checkBoxPreference.V());
                return true;
            }
            if (str.equals("settings_voip_shake")) {
                CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) preference;
                ho.l.j(checkBoxPreference2.V());
                initView();
                com.tencent.mm.sdk.platformtools.x8.L1(this, checkBoxPreference2.V());
                return true;
            }
            if (str.equals("settings_voip_sound")) {
                ho.l.m(((CheckBoxPreference) preference).V());
                initView();
                return true;
            }
        }
        if (str.equals("settings_sound")) {
            CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) preference;
            ho.l.l(checkBoxPreference3.V());
            initView();
            if (checkBoxPreference3.V()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 10L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 11L, 1L, false);
            }
            return true;
        }
        if (str.equals("settings_shake")) {
            CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) preference;
            ho.l.i(checkBoxPreference4.V());
            initView();
            if (checkBoxPreference4.V()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 16L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 17L, 1L, false);
            }
            com.tencent.mm.sdk.platformtools.x8.L1(this, checkBoxPreference4.V());
            return true;
        }
        if (str.equals("settings_special_scene_notification_sound_and_shake")) {
            Intent intent = new Intent();
            intent.setClass(this, SettingsSpecialSceneNotificationUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsNotificationUI", "goSettingsSpecialSceneNotificationUI", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsNotificationUI", "goSettingsSpecialSceneNotificationUI", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_msg_notification_content_title")) {
            wp3.c cVar = wp3.c.f394251d;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            Intent intent2 = new Intent(context, (Class<?>) MMCommonActivity.class);
            j45.t.e(intent2, true);
            d05.j0.a(intent2, mi.class);
            Iterator it = MMReportPreference.f151978e.iterator();
            while (it.hasNext()) {
                d05.j0.a(intent2, (Class) it.next());
                if (!wk5.n0.K("SettingsNotificationBannerUI")) {
                    intent2.putExtra("KEY_CUSTOM_PAGE_NAME", "SettingsNotificationBannerUI");
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/utils/SettingsNotificationHelper", "gotoDetail", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/setting/utils/SettingsNotificationHelper", "gotoDetail", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_new_msg_notification_switch")) {
            CheckBoxPreference checkBoxPreference5 = (CheckBoxPreference) preference;
            if (checkBoxPreference5.V()) {
                ho.l.n(true);
                initView();
                mp3.e.f306153a.b(mp3.d.f306148e);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[2];
                objArr[0] = 3;
                objArr[1] = Integer.valueOf(this.f151184g ? 1 : 2);
                g0Var.c(29634, objArr);
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, false);
                i1Var.r(com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.dmw, (ViewGroup) null), false);
                i1Var.f198461i = new vi(this);
                i1Var.f198469q = new wi(this);
                i1Var.m("\u53d6\u6d88");
                i1Var.A = new xi(this);
                i1Var.f198453d = new yi(this);
                i1Var.u();
            }
            if (!eo.h.c(26) || ho.b.r()) {
                ho.l.n(checkBoxPreference5.V());
                initView();
                if (checkBoxPreference5.V()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 0L, 1L, false);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 1L, 1L, false);
                }
                nt0.k8.b(true, false);
            } else {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
                r1Var.g(getString(R.string.df4));
                r1Var.a(false);
                r1Var.b(new ri(this));
                r1Var.o();
            }
            return true;
        }
        if (str.equals("settings_new_voip_msg_invite_notification")) {
            if (((CheckBoxPreference) preference).V()) {
                ho.l.o(true);
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.idkeyStat(500L, 2L, 1L, false);
                nt0.k8.b(false, true);
                initView();
                mp3.e.f306153a.b(mp3.d.f306149f);
                Object[] objArr2 = new Object[2];
                objArr2[0] = 4;
                objArr2[1] = Integer.valueOf(this.f151184g ? 1 : 2);
                g0Var2.c(29634, objArr2);
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, false);
                i1Var2.r(com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.dmx, (ViewGroup) null), false);
                i1Var2.f198461i = new zi(this);
                i1Var2.f198469q = new aj(this);
                i1Var2.m("\u53d6\u6d88");
                i1Var2.A = new bj(this);
                i1Var2.f198453d = new ni(this);
                i1Var2.u();
            }
            return true;
        }
        if (str.equals("settings_new_msg_show_detail")) {
            boolean zV5 = ((CheckBoxPreference) preference).V();
            ho.l.k(zV5);
            O6(!zV5, 2048L, 10);
            return true;
        }
        if (str.equals("setting_news_notification")) {
            M6(new oi(this), po4.a.a());
        }
        if (str.equals("setting_voip_notification")) {
            pi piVar = new pi(this);
            ((p80.q0) ((q80.w0) bv4.n0.c(q80.w0.class))).getClass();
            M6(piVar, tl3.i0.h(""));
        }
        if (str.equals("settings_new_msg_notification_channel_sound") || str.equals("settings_new_msg_notification_ringtone")) {
            Intent intent3 = new Intent(getContext(), (Class<?>) SettingMessageRingtoneUI.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsNotificationUI", "goSettingWechatRingtone", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsNotificationUI", "goSettingWechatRingtone", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_notification_ringtone")) {
            ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).getClass();
            tl3.u.f365573f.b(this, 1);
        }
        if (str.equals("settings_notification_hear_ringtone_when_call_me")) {
            boolean zV6 = ((CheckBoxPreference) preference).V();
            ho.b.s().edit().putBoolean("settings_ringtone_allow_hear", zV6).commit();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : KEY_RINGTONE_CAN_HEAR: %B", Boolean.valueOf(zV6));
            O6(zV6, 1073741824L, 71);
        }
        if (str.equals("settings_new_msg_notification_sound")) {
            CheckBoxPreference checkBoxPreference6 = (CheckBoxPreference) preference;
            ho.l.l(checkBoxPreference6.V());
            initView();
            if (checkBoxPreference6.V()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 10L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 11L, 1L, false);
            }
            return true;
        }
        if (!str.equals("settings_new_msg_notification_shake")) {
            return false;
        }
        CheckBoxPreference checkBoxPreference7 = (CheckBoxPreference) preference;
        ho.l.i(checkBoxPreference7.V());
        initView();
        if (checkBoxPreference7.V()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 16L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 17L, 1L, false);
        }
        com.tencent.mm.sdk.platformtools.x8.L1(this, checkBoxPreference7.V());
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
    }
}
