package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.autogen.events.FcmUnRegisterEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.plugin.account.ui.MMFBAuthUI;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public class SettingsMoreSafeUI extends MMReportPreference implements ht4.x0, com.tencent.mm.modelbase.u0 {

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f151169f;

    /* renamed from: g */
    public String f151170g = null;

    /* renamed from: h */
    public String f151171h;

    /* renamed from: i */
    public final SparseIntArray f151172i;

    public SettingsMoreSafeUI() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.f151172i = sparseIntArray;
        sparseIntArray.put(0, R.string.iqc);
        sparseIntArray.put(-82, R.string.inx);
        sparseIntArray.put(-83, R.string.inu);
        sparseIntArray.put(-84, R.string.inv);
        sparseIntArray.put(-85, R.string.inq);
        sparseIntArray.put(-86, R.string.iny);
    }

    public final void M6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_facebook");
        if (preferenceH == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsMoreSafeUI", "updateFacebook Preference null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.i9.MeSetSecurityFacebook.h() || !nt0.w1.D()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).v(preferenceH);
        } else if (nt0.w1.v()) {
            preferenceH.P((String) rg0.j1.u().d().l(65826, null));
        } else {
            preferenceH.P(getString(R.string.ipy));
        }
    }

    public final void N6() {
        Collection collectionI0;
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_email_addr");
        nh5.a.d(null, normalIconNewTipPreference);
        String email = (String) rg0.j1.u().d().l(5, null);
        Integer num = (Integer) rg0.j1.u().d().l(7, null);
        normalIconNewTipPreference.h0(0);
        normalIconNewTipPreference.f186154l1 = R.dimen.r;
        TextView textView = normalIconNewTipPreference.B1;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(r7, R.dimen.r) * is4.a.m(normalIconNewTipPreference.I1));
        }
        if (num == null || (num.intValue() & 2) == 0 || com.tencent.mm.sdk.platformtools.x8.K0(email)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(email)) {
                normalIconNewTipPreference.j0(getString(R.string.inp), -1, getColor(R.color.FG_1));
                return;
            } else {
                normalIconNewTipPreference.j0(getString(R.string.iqj), -1, getColor(R.color.FG_1));
                return;
            }
        }
        kotlin.jvm.internal.o.g(email, "email");
        List listE = new wk5.t("@").e(email, 0);
        if (listE.isEmpty()) {
            collectionI0 = ph5.p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = ph5.p0.f327427d;
        }
        String[] strArr = (String[]) collectionI0.toArray(new String[0]);
        if (strArr.length == 2) {
            String str = strArr[0];
            String str2 = strArr[1];
            email = (str.charAt(0) + "****" + str.charAt(str.length() - 1)) + '@' + str2;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsEmailUtil", "invalid email address", null);
        }
        normalIconNewTipPreference.j0(email, -1, getColor(R.color.FG_1));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6() {
        /*
            r7 = this;
            com.tencent.mm.ui.base.preference.r r0 = r7.f151169f
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            java.lang.String r1 = "settings_phone_security"
            com.tencent.mm.ui.base.preference.Preference r0 = r0.h(r1)
            com.tencent.mm.ui.base.preference.IconSwitchKeyValuePreference r0 = (com.tencent.mm.ui.base.preference.IconSwitchKeyValuePreference) r0
            r2 = 0
            if (r0 != 0) goto L19
            java.lang.String r0 = "MicroMsg.SettingsMoreSafeUI"
            java.lang.String r1 = "phone_security preference is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
            return
        L19:
            boolean r3 = com.tencent.mm.sdk.platformtools.a0.c()
            r4 = 1
            if (r3 != 0) goto L67
            boolean r3 = nt0.b2.X()
            if (r3 == 0) goto L27
            goto L67
        L27:
            java.lang.Class<x20.i> r1 = x20.i.class
            bv4.m r1 = bv4.n0.c(r1)
            x20.i r1 = (x20.i) r1
            w20.e r1 = (w20.e) r1
            r1.getClass()
            ke0.a r1 = ke0.a.g()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC
            boolean r5 = r1.f288768c
            r6 = 0
            if (r5 != 0) goto L49
            java.lang.String r1 = "MicroMsg.NewBadge"
            java.lang.String r3 = "queryHasDotSourceValue NewBadge has not initialized"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r3, r2)
        L47:
            r4 = r6
            goto L5b
        L49:
            ke0.g r2 = r1.f288766a
            ke0.e r2 = r2.b(r3)
            if (r2 != 0) goto L52
        L51:
            goto L47
        L52:
            java.lang.String r2 = r2.f288778d
            int r1 = r1.k(r2)
            if (r1 != 0) goto L5b
            goto L51
        L5b:
            if (r4 == 0) goto L61
            r0.i0(r6)
            goto L66
        L61:
            r1 = 8
            r0.i0(r1)
        L66:
            return
        L67:
            com.tencent.mm.ui.base.preference.r r0 = r7.f151169f
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsMoreSafeUI.O6():void");
    }

    public final void P6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_bind_qq");
        if (preferenceH == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsMoreSafeUI", "updateUin Preference null", null);
            return;
        }
        int iIntValue = ((Integer) rg0.j1.u().d().l(9, 0)).intValue();
        if (iIntValue == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMoreSafeUI", "updateUin 0 Preference", null);
            if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BindQQSwitch"), 1) != 1) {
                ((com.tencent.mm.ui.base.preference.h0) this.f151169f).m("settings_uin", true);
            } else {
                preferenceH.O(R.string.ipy);
            }
        } else {
            preferenceH.P("" + new rj.v(iIntValue));
        }
        if (com.tencent.mm.sdk.platformtools.i9.MeSetSecurityQQ.h()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).v(preferenceH);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        P6();
        N6();
        M6();
        O6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.ca;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iti);
        this.f151169f = getPreferenceScreen();
        if (((Integer) rg0.j1.u().d().l(9, 0)).intValue() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMoreSafeUI", "summerqq BindQQSwitch bindqq", null);
        } else if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BindQQSwitch"), 1) != 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).m("settings_uin", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMoreSafeUI", "summerqq BindQQSwitch off", null);
        }
        this.f151170g = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("CloseAcctUrl");
        setBackBtn(new di(this));
        ((com.tencent.mm.ui.base.preference.h0) this.f151169f).m("settings_email_bind_tip_wechat", true);
        NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_email_addr");
        if (((com.tencent.mm.plugin.newtips.model.q) jc3.i.ga().c(new nc3.c(53)).first) == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).m("settings_email_bind_tip_wechat", false);
            normalIconNewTipPreference.k0(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 2 && i17 == -1) {
            if (rg0.j1.d() != null && rg0.j1.d().f66669d != null) {
                rg0.j1.d().f66669d.x(false);
            }
            new FcmUnRegisterEvent().e();
            ((com.tencent.mm.app.f7) hp3.g.a()).getClass();
            com.tencent.mm.booter.p2.c();
            rg0.j1.u().d().e(this);
            LogoutEvent logoutEvent = new LogoutEvent();
            dl.ij ijVar = logoutEvent.f51831g;
            ijVar.getClass();
            ijVar.f213154a = 3;
            logoutEvent.e();
            BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
            backupProcessMgrExitEvent.f51340g.f213367a = true;
            backupProcessMgrExitEvent.e();
            com.tencent.mm.sdk.platformtools.f3.b("show_whatsnew");
            rg0.k2.a(this, true);
            Intent intent2 = new Intent();
            intent2.addFlags(67108864);
            intent2.putExtra("Intro_Switch", true);
            ((com.tencent.mm.app.p7) hp3.g.b()).r(intent2, getContext());
            finish();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(256, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMoreSafeUI", str + " item has been clicked!", null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (str.equals("settings_facebook")) {
            if (com.tencent.mm.sdk.platformtools.i9.MeSetSecurityFacebook.k(this, null)) {
                startActivity(MMFBAuthUI.class);
            }
            return true;
        }
        if (str.equals("settings_email_addr")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).w("settings_email_bind_tip_wechat");
            ((NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_email_addr")).k0(false);
            rg0.j1.d().s(256, this);
            ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).Ia(getContext());
            jc3.i.ga().a(53);
            return true;
        }
        if (str.equals("settings_bind_qq")) {
            if (com.tencent.mm.sdk.platformtools.i9.MeSetSecurityQQ.k(this, null)) {
                ((com.tencent.mm.app.p7) hp3.g.b()).g(new Intent(), this);
            }
            return true;
        }
        if (str.equals("settings_phone_security")) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().q(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, false);
            ((IconPreference) preference).i0(8);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10939, Integer.valueOf(((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DEVICE_PROTECT_SECURITY_STATUS_INT_SYNC, 0)).intValue()));
            zi4.f fVar = new zi4.f(this);
            fVar.f445103b = "mmdownloadapp_HMNgrd6q8lVpXoJy7Y";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        } else if (str.equals("settings_delete_account")) {
            Intent intent = new Intent();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f151170g)) {
                intent.putExtra("rawUrl", this.f151170g + "&lang=" + com.tencent.mm.sdk.platformtools.k2.f(getContext()));
                intent.putExtra("showShare", true);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                oq4.l.n(getContext(), "webview", ".ui.tools.WebViewUI", intent, 2);
            }
        } else if (str.equals("settings_dump_personal_data")) {
            Intent intent2 = new Intent();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f151171h)) {
                intent2.putExtra("rawUrl", this.f151171h);
                intent2.putExtra("showShare", false);
                intent2.putExtra("needRedirect", false);
                intent2.putExtra("neverGetA8Key", false);
                intent2.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent2, null);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        P6();
        N6();
        M6();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("ShowExportUserDataEntry");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            this.f151171h = "";
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).m("settings_dump_personal_data", true);
        } else {
            this.f151171h = strD;
        }
        O6();
        ((com.tencent.mm.ui.base.preference.h0) this.f151169f).v(((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_about_domainmail"));
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f151170g)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151169f).v(((com.tencent.mm.ui.base.preference.h0) this.f151169f).h("settings_delete_account"));
        }
        rg0.j1.d().a(256, this);
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        if (n1Var.getType() == 256) {
            if (i16 != 0 || i17 != 0) {
                ((com.tencent.mm.app.f7) hp3.g.a()).getClass();
                if (com.tencent.mm.ui.ic.a(this, i16, i17, str, 4)) {
                    return;
                }
            }
            int i18 = this.f151172i.get(i17);
            String string = getString(R.string.iqb, Integer.valueOf(i16), Integer.valueOf(i17));
            if (i18 != 0) {
                try {
                    string = getString(i18);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsMoreSafeUI", "try get string by id %d, fail:%s", Integer.valueOf(i18), e16.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsMoreSafeUI", e16, "", new Object[0]);
                }
            }
            tw4.e1.S(getContext(), string);
        }
    }
}
