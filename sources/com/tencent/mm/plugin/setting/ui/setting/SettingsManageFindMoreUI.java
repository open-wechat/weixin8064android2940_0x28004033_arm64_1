package com.tencent.mm.plugin.setting.ui.setting;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent;
import com.tencent.mm.autogen.mmdata.rpt.DiscoverViewEntranceSettingStruct;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.pw2;

/* loaded from: classes9.dex */
public class SettingsManageFindMoreUI extends MMPreference {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f151103r = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f151104e;

    /* renamed from: i, reason: collision with root package name */
    public int f151108i;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f151105f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f151106g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f151107h = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public boolean f151109m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f151110n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f151111o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f151112p = false;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f151113q = true;

    public void M6() {
        HashMap map = this.f151107h;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            HashMap map2 = this.f151106g;
            if (map2.containsKey(Integer.valueOf(iIntValue)) && map2.get(Integer.valueOf(iIntValue)) != map.get(Integer.valueOf(iIntValue))) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15185, Integer.valueOf(iIntValue), map.get(Integer.valueOf(iIntValue)), 1);
                if (iIntValue == 0) {
                    if (((Integer) map.get(Integer.valueOf(iIntValue))).intValue() == 0) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_ENTRY_SWITCH_INT, -1);
                    } else if (((Integer) map.get(Integer.valueOf(iIntValue))).intValue() == 1) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_ENTRY_SWITCH_INT, 1);
                    }
                }
            }
        }
    }

    public boolean N6(long j16) {
        return (j16 & this.f151104e) != 0;
    }

    public boolean O6(long j16) {
        return (j16 & ((long) this.f151108i)) == 0;
    }

    public void P6() {
        ShouldShowAppBrandEntranceInFindMoreEvent shouldShowAppBrandEntranceInFindMoreEvent = new ShouldShowAppBrandEntranceInFindMoreEvent();
        shouldShowAppBrandEntranceInFindMoreEvent.f52121g.f213712a = true;
        shouldShowAppBrandEntranceInFindMoreEvent.e();
        boolean z16 = shouldShowAppBrandEntranceInFindMoreEvent.f52122h.f213787a;
        boolean z17 = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).X7() == 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "shouldShowMiniProgram %s, isTeenModeAndNotAccessRight:%s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_miniprogram_switch");
        checkBoxPreference.f186195v = false;
        if (!z16 || z17) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_miniprogram_switch", true);
        } else {
            boolean zN6 = N6(16777216L);
            HashMap map = this.f151106g;
            if (zN6) {
                checkBoxPreference.W(false);
                map.put(8, 0);
            } else {
                checkBoxPreference.W(true);
                map.put(8, 1);
            }
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryAppbrand, "settings_miniprogram_switch");
    }

    public void Q6() {
        boolean zXg = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showFinder %s", Boolean.valueOf(zXg));
        boolean z16 = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).X7() == 2;
        if (!zXg || z16) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_finder_switch", true);
            return;
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_finder_switch");
        checkBoxPreference.f186195v = false;
        boolean zN6 = N6(34359738368L);
        HashMap map = this.f151106g;
        if (zN6) {
            checkBoxPreference.W(false);
            map.put(11, 0);
        } else {
            checkBoxPreference.W(true);
            map.put(11, 1);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryChannels, "settings_finder_switch");
    }

    public void R6() {
        boolean z16;
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_look_switch");
        checkBoxPreference.f186195v = false;
        boolean z17 = !N6(67108864L);
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_look_switch", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "european user", null);
            z17 = false;
            z16 = false;
        } else {
            z16 = true;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "isInExperiment %s ,openLook %s, isTeenMode:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zIsTeenMode));
        HashMap map = this.f151106g;
        if (z16 && z17 && !zIsTeenMode) {
            checkBoxPreference.W(true);
            map.put(10, 1);
        } else if (!z16 || zIsTeenMode) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_look_switch", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_look_switch", false);
            checkBoxPreference.W(false);
            map.put(10, 0);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryLooks, "settings_look_switch");
    }

    public void S6() {
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_search_switch");
        checkBoxPreference.f186195v = false;
        boolean zN6 = N6(2097152L);
        HashMap map = this.f151106g;
        if (zN6) {
            checkBoxPreference.W(false);
            map.put(3, 0);
        } else {
            checkBoxPreference.W(true);
            map.put(3, 1);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoverySearch, "settings_search_switch");
    }

    public final void T6(CheckBoxPreference checkBoxPreference, int i16, String str, String str2, i90.s0 s0Var) throws Resources.NotFoundException {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = getContext().getResources().getString(R.string.f48776ik0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str2 = getContext().getResources().getString(R.string.ijz);
        }
        yp3.k0.g(this, str, str2, "", new jf(this, checkBoxPreference, i16, s0Var));
    }

    public void U6(boolean z16) {
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ma("labs_browse", z16);
        if (z16) {
            this.f151104e &= -67108865;
        } else {
            this.f151104e |= 67108864;
        }
    }

    public void V6(boolean z16, long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "switch ext change : open = " + z16 + " item value = " + j16 + " functionId = " + i16, null);
        if (z16) {
            this.f151104e = (~j16) & this.f151104e;
        } else {
            this.f151104e = j16 | this.f151104e;
        }
        this.f151105f.put(Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2));
    }

    public final void W6(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "switch plugin flag, open %s, flag %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (z16) {
            this.f151108i &= ~i16;
        } else {
            this.f151108i |= i16;
        }
    }

    public void X6(CheckBoxPreference checkBoxPreference, boolean z16, boolean z17) {
        if (z16) {
            if (z17) {
                return;
            }
            V6(z16, 2097152L, 50);
        } else {
            mh4.b1 b1Var = (mh4.b1) bv4.n0.c(mh4.b1.class);
            mf mfVar = new mf(this, checkBoxPreference, z17, z16);
            ((com.tencent.mm.plugin.websearch.r1) b1Var).aa();
            mfVar.run();
        }
    }

    public final void Y6(com.tencent.mm.sdk.platformtools.i9 i9Var, String str) {
        if (i9Var.n()) {
            if (i9Var.h()) {
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m(str, true);
                return;
            }
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(str);
            checkBoxPreference.H(false);
            checkBoxPreference.a0();
            lf lfVar = new lf(this, i9Var);
            checkBoxPreference.S = lfVar;
            View view = checkBoxPreference.R;
            if (view != null) {
                view.setOnClickListener(lfVar);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public com.tencent.mm.ui.base.preference.h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (!(this instanceof SettingsManageFindOtherServiceUI)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "oplog extstatus:" + this.f151104e + ",pluginFlag:" + this.f151108i, null);
            rg0.j1.u().d().w(147457, Long.valueOf(this.f151104e));
            rg0.j1.u().d().w(34, Integer.valueOf(this.f151108i));
            HashMap map = this.f151105f;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                pw2 pw2Var = new pw2();
                pw2Var.f407714d = iIntValue;
                pw2Var.f407715e = iIntValue2;
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            }
            map.clear();
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", this.f151108i, "", 0, "", 0));
        }
        M6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        boolean zX = nt0.b2.X();
        this.f151111o = zX;
        return zX ? R.xml.f50460c9 : R.xml.f50458c7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Class cls;
        setMMTitle(R.string.is_);
        setBackBtn(new kf(this));
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_sns_switch");
        checkBoxPreference.f186195v = false;
        boolean zO6 = O6(32768L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "openSns %s", Boolean.valueOf(zO6));
        HashMap map = this.f151106g;
        if (zO6) {
            checkBoxPreference.W(true);
            map.put(0, 1);
        } else {
            checkBoxPreference.W(false);
            map.put(0, 0);
        }
        Q6();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        v52.p3 p3Var = v52.p3.f378610a;
        boolean zF = p3Var.f();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showFinderLiveEntry %s", Boolean.valueOf(zF));
        if (((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).fa()) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_finder_live_switch", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_finder_live_above_look_switch", true);
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        if (!zF || zIsTeenMode) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_finder_live_switch", true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_finder_live_above_look_switch", true);
        } else {
            CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).aa());
            checkBoxPreference2.f186195v = false;
            if (N6(9007199254740992L)) {
                checkBoxPreference2.W(false);
                map.put(13, 0);
            } else {
                checkBoxPreference2.W(true);
                map.put(13, 1);
            }
            Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryFinderLive, ((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).aa());
        }
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_scan_switch");
        checkBoxPreference3.f186195v = false;
        if (N6(1048576L)) {
            checkBoxPreference3.W(false);
            map.put(1, 0);
        } else {
            checkBoxPreference3.W(true);
            map.put(1, 1);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.GlobalScan, "settings_scan_switch");
        CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_shake_switch");
        checkBoxPreference4.f186195v = false;
        boolean zO62 = O6(256L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "openShake %s", Boolean.valueOf(zO62));
        if (zO62) {
            checkBoxPreference4.W(true);
            map.put(2, 1);
        } else {
            checkBoxPreference4.W(false);
            map.put(2, 0);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryShake, "settings_shake_switch");
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_shake_switch", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_shake_switch", false);
        }
        R6();
        S6();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        if (p3Var.g()) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_switch", true);
            CheckBoxPreference checkBoxPreference5 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_nearby_live_friend_switch");
            checkBoxPreference5.f186195v = false;
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            if (p3Var.f()) {
                checkBoxPreference5.S(getContext().getResources().getString(R.string.cfp));
            } else {
                checkBoxPreference5.S(getContext().getResources().getString(R.string.h6s));
            }
            CheckBoxPreference checkBoxPreference6 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_nearby_live_friend_person_switch");
            checkBoxPreference6.f186195v = false;
            cls = l44.a0.class;
            boolean z16 = !N6(70368744177664L);
            boolean zO63 = O6(512L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "openNearbyLiveFriends:%s openNearbyLiveFriendsPerson:%s", Boolean.valueOf(z16), Boolean.valueOf(zO63));
            if (z16) {
                checkBoxPreference5.W(true);
                map.put(5, 1);
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_person_switch", false);
            } else {
                checkBoxPreference5.W(false);
                map.put(5, 0);
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_person_switch", true);
            }
            if (zO63) {
                checkBoxPreference6.W(true);
                map.put(4, 1);
            } else {
                checkBoxPreference6.W(false);
                map.put(4, 0);
            }
            Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearbyLiveFriends, "settings_nearby_live_friend_switch");
            Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearbyLiveFriendsPerson, "settings_nearby_live_friend_person_switch");
            if (((l44.a0) bv4.n0.c(cls)).isTeenMode()) {
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_switch", true);
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_person_switch", true);
            } else {
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_switch", false);
            }
        } else {
            cls = l44.a0.class;
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_switch", true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_person_switch", true);
            CheckBoxPreference checkBoxPreference7 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_nearby_switch");
            checkBoxPreference7.f186195v = false;
            boolean zO64 = O6(512L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "openNearby %s", Boolean.valueOf(zO64));
            if (zO64) {
                checkBoxPreference7.W(true);
                map.put(4, 1);
            } else {
                checkBoxPreference7.W(false);
                map.put(4, 0);
            }
            Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearby, "settings_nearby_switch");
            if (((l44.a0) bv4.n0.c(cls)).isTeenMode()) {
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_switch", true);
            } else {
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_switch", false);
            }
        }
        qp4.q qVarA = qp4.r.a();
        boolean z17 = qVarA != null && ((com.tencent.mm.plugin.subapp.jdbiz.q) qVarA).Fa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showShopping %s", Boolean.valueOf(z17));
        boolean zIsTeenMode2 = ((l44.a0) bv4.n0.c(cls)).isTeenMode();
        CheckBoxPreference checkBoxPreference8 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_shopping_switch");
        checkBoxPreference8.f186195v = false;
        if (!z17 || zIsTeenMode2) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_shopping_switch", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_shopping_switch", false);
        }
        if (N6(4194304L)) {
            checkBoxPreference8.W(false);
            map.put(6, 0);
        } else {
            checkBoxPreference8.W(true);
            map.put(6, 1);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryShop, "settings_shopping_switch");
        vt2.b1 b1VarA = vt2.a1.a();
        CheckBoxPreference checkBoxPreference9 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_game_switch");
        checkBoxPreference9.f186195v = false;
        boolean zIsTeenMode3 = ((l44.a0) bv4.n0.c(cls)).isTeenMode();
        if (b1VarA == null || !((com.tencent.mm.plugin.game.h0) b1VarA).Ba(this) || zIsTeenMode3) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_game_switch", true);
        } else if (N6(8388608L)) {
            checkBoxPreference9.W(false);
            map.put(7, 0);
        } else {
            checkBoxPreference9.W(true);
            map.put(7, 1);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryGame, "settings_game_switch");
        P6();
        CheckBoxPreference checkBoxPreference10 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_wechatout_switch");
        boolean z18 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("WCOEntranceSwitch", 0) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showWeChatOut %s", Boolean.valueOf(z18));
        if (z18) {
            checkBoxPreference10.f186195v = false;
            if (N6(33554432L)) {
                checkBoxPreference10.W(false);
                map.put(9, 0);
            } else {
                checkBoxPreference10.W(true);
                map.put(9, 1);
            }
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_wechatout_switch", true);
        }
        Y6(com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryWeChatOut, "settings_wechatout_switch");
        if (nt0.b2.X()) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_switch_bottom_tip", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151110n = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ExtFunctionSwitchEntry", 0) == 1;
        this.f151109m = nt0.w1.I().booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "onCreate isShowWechatUserDialog = " + this.f151110n + "\uff0c isOverseaNewUser = " + this.f151109m, null);
        this.f151104e = nt0.w1.k();
        this.f151111o = nt0.b2.X();
        String strF = com.tencent.mm.sdk.platformtools.k2.f(this);
        if ("zh_CN".equals(strF) || "zh_HK".equals(strF) || "zh_TW".equals(strF)) {
            this.f151112p = true;
        } else {
            this.f151112p = false;
        }
        this.f151108i = nt0.w1.o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "onCreate extStatus %d, pluginFlag %d", Long.valueOf(this.f151104e), Integer.valueOf(this.f151108i));
        initView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws Resources.NotFoundException {
        int i16;
        int i17;
        boolean z16;
        int i18;
        int i19;
        int i26;
        boolean z17;
        if (!(preference instanceof CheckBoxPreference)) {
            return true;
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "click pref key %s", str);
        boolean z18 = false;
        if (str.equals("settings_sns_switch")) {
            W6(checkBoxPreference.V(), 32768);
            i19 = 0;
        } else if (str.equals("settings_scan_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.GlobalScan.k(this, null)) {
                return true;
            }
            V6(checkBoxPreference.V(), 1048576L, 49);
            i19 = 1;
        } else if (str.equals("settings_search_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoverySearch.k(this, null)) {
                return true;
            }
            if (this.f151111o && this.f151110n && checkBoxPreference.V()) {
                yp3.k0.h(this, 2097152L, checkBoxPreference, new ef(this, checkBoxPreference), 2);
                i16 = -1;
                i19 = i16;
                z18 = false;
            } else {
                i16 = 3;
                if (this.f151111o && this.f151110n && !checkBoxPreference.V()) {
                    T6(checkBoxPreference, 3, getContext().getResources().getString(R.string.ijy), getContext().getResources().getString(R.string.ijx), null);
                    i19 = i16;
                    z18 = true;
                } else {
                    X6(checkBoxPreference, checkBoxPreference.V(), false);
                    i19 = 3;
                }
            }
        } else if (str.equals("settings_shopping_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryShop.k(this, null)) {
                return true;
            }
            V6(checkBoxPreference.V(), 4194304L, 51);
            i19 = 6;
        } else if (str.equals("settings_game_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryGame.k(this, null)) {
                return true;
            }
            V6(checkBoxPreference.V(), 8388608L, 52);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, checkBoxPreference.V() ? 0L : 1L, 1L, false);
            i19 = 7;
        } else if (str.equals("settings_miniprogram_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryAppbrand.k(this, null)) {
                return true;
            }
            byte b16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_oversea_close_service_dialog_enable, 0) == 1;
            if (this.f151111o && this.f151110n && checkBoxPreference.V()) {
                yp3.k0.h(this, 16777216L, checkBoxPreference, new ff(this, checkBoxPreference), 2);
                z17 = false;
                i26 = -1;
            } else if (this.f151111o && this.f151110n && b16 == true && !checkBoxPreference.V()) {
                i26 = 8;
                T6(checkBoxPreference, 8, getContext().getResources().getString(R.string.iju), getContext().getResources().getString(R.string.ijt), new gf(this));
                z17 = true;
            } else {
                V6(checkBoxPreference.V(), 16777216L, 53);
                if (!checkBoxPreference.V()) {
                    ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).da();
                }
                i26 = 8;
                z17 = false;
            }
            int i27 = i26;
            z18 = z17;
            i19 = i27;
        } else if (str.equals("settings_wechatout_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryWeChatOut.k(this, null)) {
                return true;
            }
            V6(checkBoxPreference.V(), 33554432L, 54);
            i19 = 9;
        } else if (str.equals("settings_shake_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryShake.k(this, null)) {
                return true;
            }
            W6(checkBoxPreference.V(), 256);
            i19 = 2;
        } else if (!str.equals("settings_nearby_switch")) {
            if (str.equals("settings_nearby_live_friend_switch")) {
                if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearbyLiveFriends.k(this, null)) {
                    return true;
                }
                V6(checkBoxPreference.V(), 70368744177664L, 61);
                ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_nearby_live_friend_person_switch", !checkBoxPreference.V());
                long j16 = checkBoxPreference.V() ? 1L : 0L;
                DiscoverViewEntranceSettingStruct discoverViewEntranceSettingStruct = new DiscoverViewEntranceSettingStruct();
                discoverViewEntranceSettingStruct.f53106d = 12L;
                discoverViewEntranceSettingStruct.f53107e = j16;
                discoverViewEntranceSettingStruct.f53108f = 1L;
                discoverViewEntranceSettingStruct.k();
                com.tencent.mm.sdk.platformtools.m2.j("FindMoreSettingReport", "reportSwitch " + discoverViewEntranceSettingStruct.n(), null);
                i16 = 5;
            } else if (str.equals("settings_nearby_live_friend_person_switch")) {
                if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearbyLiveFriendsPerson.k(this, null)) {
                    return true;
                }
                W6(checkBoxPreference.V(), 512);
                long j17 = checkBoxPreference.V() ? 1L : 0L;
                DiscoverViewEntranceSettingStruct discoverViewEntranceSettingStruct2 = new DiscoverViewEntranceSettingStruct();
                discoverViewEntranceSettingStruct2.f53106d = 12L;
                discoverViewEntranceSettingStruct2.f53107e = j17;
                discoverViewEntranceSettingStruct2.f53108f = 1L;
                discoverViewEntranceSettingStruct2.k();
                com.tencent.mm.sdk.platformtools.m2.j("FindMoreSettingReport", "reportSwitch " + discoverViewEntranceSettingStruct2.n(), null);
                i16 = 12;
            } else if (str.equals("settings_look_switch")) {
                if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryLooks.k(this, null)) {
                    return true;
                }
                if (this.f151111o && this.f151110n && checkBoxPreference.V()) {
                    yp3.k0.h(this, 67108864L, checkBoxPreference, new hf(this, checkBoxPreference), 2);
                    i16 = -1;
                } else {
                    i16 = 10;
                    if (this.f151113q || !this.f151111o || !this.f151110n || checkBoxPreference.V()) {
                        U6(checkBoxPreference.V());
                    } else {
                        T6(checkBoxPreference, 10, getContext().getResources().getString(R.string.f48776ik0), getContext().getResources().getString(R.string.ijz), null);
                        i19 = i16;
                        z18 = true;
                    }
                }
            } else if (str.equals("settings_finder_switch")) {
                if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryChannels.k(this, null)) {
                    return true;
                }
                boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_oversea_close_service_dialog_enable, 1) == 1;
                if (this.f151111o && this.f151110n && checkBoxPreference.V()) {
                    yp3.k0.h(this, 34359738368L, checkBoxPreference, new Cif(this, checkBoxPreference), 2);
                    i17 = -1;
                } else {
                    i17 = 11;
                    if (this.f151111o && this.f151110n && z19 && !checkBoxPreference.V()) {
                        T6(checkBoxPreference, 11, getContext().getResources().getString(R.string.ijw), getContext().getResources().getString(R.string.ijv), null);
                        z16 = true;
                        i18 = 11;
                        i19 = i18;
                        z18 = z16;
                    } else {
                        V6(checkBoxPreference.V(), 34359738368L, 57);
                    }
                }
                i18 = i17;
                z16 = false;
                i19 = i18;
                z18 = z16;
            } else if (!str.equals(((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).aa())) {
                i16 = -1;
            } else {
                if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryFinderLive.k(this, null)) {
                    return true;
                }
                V6(checkBoxPreference.V(), 9007199254740992L, 65);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "switch finderlive 65", null);
                long j18 = checkBoxPreference.V() ? 1L : 0L;
                DiscoverViewEntranceSettingStruct discoverViewEntranceSettingStruct3 = new DiscoverViewEntranceSettingStruct();
                discoverViewEntranceSettingStruct3.f53106d = 13L;
                discoverViewEntranceSettingStruct3.f53107e = j18;
                discoverViewEntranceSettingStruct3.f53108f = 1L;
                discoverViewEntranceSettingStruct3.k();
                com.tencent.mm.sdk.platformtools.m2.j("FindMoreSettingReport", "reportSwitch " + discoverViewEntranceSettingStruct3.n(), null);
                i16 = 13;
            }
            i19 = i16;
            z18 = false;
        } else {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearby.k(this, null)) {
                return true;
            }
            W6(checkBoxPreference.V(), 512);
            i19 = 4;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsManageFindMoreUI", "needShowCloseSwitchDilaogTips = %s", Boolean.valueOf(z18));
        if (!z18) {
            boolean zV = checkBoxPreference.V();
            if (i19 >= 0) {
                this.f151107h.put(Integer.valueOf(i19), Integer.valueOf(zV ? 1 : 0));
            }
        }
        return true;
    }
}
