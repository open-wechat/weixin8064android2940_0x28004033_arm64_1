package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsManageFindMoreV2UI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SettingsManageFindMoreV2UI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public long f151114e;

    /* renamed from: f, reason: collision with root package name */
    public int f151115f;

    /* renamed from: g, reason: collision with root package name */
    public long f151116g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f151117h = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f151118i = oh5.h.a(of.f151878d);

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f151119m = oh5.h.a(nf.f151849d);

    public final int M6(boolean z16, int i16) {
        return z16 ? i16 | 2 : i16 & (-3);
    }

    public final void N6(IconPreference iconPreference) {
        iconPreference.P1 = new pf(iconPreference);
    }

    public final boolean O6(long j16) {
        return (j16 & this.f151114e) != 0;
    }

    public final boolean P6(int i16, int i17) {
        return (i16 & i17) == i17;
    }

    public final boolean Q6(long j16) {
        return (this.f151116g & j16) == j16;
    }

    public final boolean R6(long j16) {
        return (j16 & ((long) this.f151115f)) == 0;
    }

    public final void S6(com.tencent.mm.sdk.platformtools.i9 i9Var, String str) {
        if (i9Var.n()) {
            if (i9Var.h()) {
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m(str, true);
                mp3.b.f306139a.d(str);
                return;
            }
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(str);
            kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.IconPreference");
            IconPreference iconPreference = (IconPreference) preferenceH;
            iconPreference.M1 = true;
            iconPreference.f186182f = new rf(i9Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T6(IconPreference iconPreference, int i16) {
        String string;
        Object[] objArr;
        try {
            mp3.b bVar = mp3.b.f306139a;
            String str = iconPreference.f186190q;
            kotlin.jvm.internal.o.f(str, "getKey(...)");
            if (!mp3.b.f306144f.contains(Long.valueOf(bVar.a(str)))) {
                mp3.b.f306143e.add(Long.valueOf(bVar.a(str)));
                mp3.b.f306141c = true;
            }
            String strConcat = "";
            if (i16 == 0) {
                iconPreference.P("");
                StringBuilder sb6 = new StringBuilder("updatePreference  IS_SHOW = ");
                sb6.append(!P6(i16, 1));
                sb6.append(" IS_NOTIFY = ");
                sb6.append(!P6(i16, 2));
                sb6.append(" IS_SHOW_NEARBY = ");
                sb6.append(!P6(i16, 4));
                string = sb6.toString();
                objArr = null;
            } else {
                if (!P6(i16, 1)) {
                    if (P6(i16, 2)) {
                        Map map = yp3.l0.f438372a;
                        String str2 = iconPreference.f186190q;
                        kotlin.jvm.internal.o.f(str2, "getKey(...)");
                        Integer num = (Integer) yp3.l0.f438372a.get(str2);
                        if (num != null ? yp3.l0.f438374c.contains(Integer.valueOf(num.intValue())) : false) {
                            strConcat = getString(R.string.isf);
                            kotlin.jvm.internal.o.f(strConcat, "getString(...)");
                        }
                    }
                    if (P6(i16, 4)) {
                        Map map2 = yp3.l0.f438372a;
                        String str3 = iconPreference.f186190q;
                        kotlin.jvm.internal.o.f(str3, "getKey(...)");
                        Integer num2 = (Integer) yp3.l0.f438372a.get(str3);
                        if (num2 != null ? yp3.l0.f438375d.contains(Integer.valueOf(num2.intValue())) : false) {
                            if (strConcat.length() > 0) {
                                strConcat = strConcat.concat("\n");
                            }
                            strConcat = strConcat + getString(R.string.isd);
                        }
                    }
                    iconPreference.P(strConcat);
                    return;
                }
                iconPreference.P(getString(R.string.ise));
                StringBuilder sb7 = new StringBuilder("updatePreference  IS_SHOW = ");
                sb7.append(!P6(i16, 1));
                sb7.append(" IS_NOTIFY = ");
                sb7.append(!P6(i16, 2));
                sb7.append(" IS_SHOW_NEARBY = ");
                sb7.append(!P6(i16, 4));
                string = sb7.toString();
                objArr = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFindMoreV2UI", string, objArr);
            iconPreference.s().putInt("perf_extra_flag", i16);
        } finally {
            StringBuilder sb8 = new StringBuilder("updatePreference  IS_SHOW = ");
            sb8.append(!P6(i16, 1));
            sb8.append(" IS_NOTIFY = ");
            sb8.append(!P6(i16, 2));
            sb8.append(" IS_SHOW_NEARBY = ");
            sb8.append(!P6(i16, 4));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFindMoreV2UI", sb8.toString(), null);
            iconPreference.s().putInt("perf_extra_flag", i16);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.cld;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cle;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return nt0.b2.X() ? R.xml.c_ : R.xml.f50459c8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0583 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0693 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04be  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 2058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreV2UI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1 && intent != null) {
            int i18 = !intent.getBooleanExtra("is_show_in_findmore", false) ? 1 : 0;
            if (!intent.getBooleanExtra("is_new_notify", false)) {
                i18 |= 2;
            }
            if (!intent.getBooleanExtra("is_show_nearby", false)) {
                i18 |= 4;
            }
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(intent.getStringExtra("perf_key"));
            IconPreference iconPreference = preferenceH instanceof IconPreference ? (IconPreference) preferenceH : null;
            if (iconPreference != null) {
                T6(iconPreference, i18);
                m42.g1 g1VarX0 = ((com.tencent.mm.plugin.finder.extension.reddot.f2) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke()).X0();
                if (g1VarX0 != null) {
                    kotlin.jvm.internal.o.f(iconPreference.f186190q, "getKey(...)");
                    m42.q qVarF = g1VarX0.f();
                    qVarF.getClass();
                    qVarF.f302381i.set(true);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        this.mController.H0(getResources().getColor(R.color.aaw));
        this.f151114e = nt0.w1.k();
        this.f151115f = nt0.w1.o();
        this.f151116g = nt0.w1.i();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFindMoreV2UI", "onCreate extStatus %d, pluginFlag %d, discoveryCtrlFlag %d", Long.valueOf(this.f151114e), Integer.valueOf(this.f151115f), Long.valueOf(this.f151116g));
        mp3.b bVar = mp3.b.f306139a;
        mp3.b.f306140b = String.valueOf(System.currentTimeMillis());
        mp3.b.f306143e.clear();
        mp3.b.f306144f.clear();
        initView();
        bVar.b(1L, bVar.a("settings_ignore"), 0L);
        ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).ma(true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference pref) {
        kotlin.jvm.internal.o.g(pref, "pref");
        String str = pref.f186190q;
        if (kotlin.jvm.internal.o.b(str, "settings_scan_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.GlobalScan.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_search_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoverySearch.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_shopping_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryShop.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_game_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryGame.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_miniprogram_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryAppbrand.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_wechatout_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryWeChatOut.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_shake_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryShake.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_nearby_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearby.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_nearby_live_friend_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearbyLiveFriends.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_look_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryLooks.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_finder_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryChannels.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, ((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).aa())) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryFinderLive.k(this, null)) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(str, "settings_ting_switch") && !com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryTing.k(this, null)) {
            return true;
        }
        IconPreference iconPreference = pref instanceof IconPreference ? (IconPreference) pref : null;
        if (iconPreference != null) {
            mp3.b bVar = mp3.b.f306139a;
            kotlin.jvm.internal.o.d(str);
            bVar.b(2L, bVar.a(str), 0L);
            int i16 = iconPreference.s().getInt("perf_extra_flag");
            Intent intent = new Intent();
            intent.putExtra("perf_key", iconPreference.f186190q);
            intent.putExtra("perf_title", iconPreference.f186184h);
            intent.putExtra("perf_icon_res", iconPreference.f186187n);
            intent.putExtra("perf_icon_color", iconPreference.f186188o);
            intent.putExtra("is_show_in_findmore", !P6(i16, 1));
            intent.putExtra("is_new_notify", !P6(i16, 2));
            intent.putExtra("is_show_nearby", !P6(i16, 4));
            StringBuilder sb6 = new StringBuilder("startHalfActivity  INTENT_PERF_IS_SHOW = ");
            sb6.append(!P6(i16, 1));
            sb6.append(" INTENT_PERF_IS_NOTIFY = ");
            sb6.append(!P6(i16, 2));
            sb6.append(" INTENT_PERF_IS_SHOW_NEARBY = ");
            sb6.append(!P6(i16, 4));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFindMoreV2UI", sb6.toString(), null);
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = getContext();
            cVar.d(intent);
            cVar.b(SettingHalfSceenDialogFragment.class);
            cVar.a("com.tencent.mm.plugin.setting.ui.setting.SettingManageFindMoreDetailUI");
            cVar.g(1);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f151114e = nt0.w1.k();
        this.f151115f = nt0.w1.o();
        this.f151116g = nt0.w1.i();
    }
}
