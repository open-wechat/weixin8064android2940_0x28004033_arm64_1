package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import wq4.fy5;
import wq4.pw2;

/* loaded from: classes7.dex */
public class SettingsSnsPrivacyUI extends MMPreference {

    /* renamed from: v */
    public static final /* synthetic */ int f151258v = 0;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f151259e;

    /* renamed from: f */
    public int f151260f;

    /* renamed from: g */
    public long f151261g;

    /* renamed from: h */
    public long f151262h;

    /* renamed from: i */
    public final HashMap f151263i = new HashMap();

    /* renamed from: m */
    public String f151264m = "";

    /* renamed from: n */
    public boolean f151265n = false;

    /* renamed from: o */
    public boolean f151266o = false;

    /* renamed from: p */
    public boolean f151267p = false;

    /* renamed from: q */
    public boolean f151268q = false;

    /* renamed from: r */
    public boolean f151269r = false;

    /* renamed from: s */
    public boolean f151270s = true;

    /* renamed from: t */
    public boolean f151271t = false;

    /* renamed from: u */
    public int f151272u = 0;

    public final void M6(LinearLayout linearLayout, int i16, int i17, boolean z16, View.OnClickListener onClickListener) {
        TextView textView = (TextView) View.inflate(getContext(), R.layout.cbx, null);
        textView.setText(i16);
        textView.setTag(Integer.valueOf(i17));
        linearLayout.addView(textView);
        textView.setOnClickListener(onClickListener);
        if (!z16) {
            textView.setContentDescription(((Object) textView.getText()) + textView.getContext().getString(R.string.db));
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
        textView.setContentDescription(((Object) textView.getText()) + textView.getContext().getString(R.string.d_));
    }

    public final void N6() {
        CheckBoxPreference checkBoxPreference;
        fy5 fy5Var = new fy5();
        if (cw3.q0.c() != null) {
            fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(this.f151264m);
        }
        if (fy5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsSnsPrivacyUI", "userinfo is null", null);
            return;
        }
        int i16 = fy5Var.f399503g;
        int i17 = fy5Var.f399504h;
        if (this.f151270s && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151259e).h("timeline_stranger_show")) != null) {
            checkBoxPreference.f186195v = false;
            boolean z16 = (i16 & 1) > 0;
            this.f151265n = z16;
            if (z16) {
                checkBoxPreference.W(false);
            } else {
                checkBoxPreference.W(true);
            }
        }
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151259e).h("timeline_recent_show_select");
        if (iconPreference != null) {
            iconPreference.f186195v = false;
            boolean z17 = i17 == 4320 && (i16 & 4096) > 0;
            this.f151266o = z17;
            boolean z18 = i17 == 72 && (i16 & 4096) > 0;
            this.f151267p = z18;
            boolean z19 = i17 == 720 && (i16 & 4096) > 0;
            this.f151269r = z19;
            this.f151268q = (i16 & 2048) > 0;
            if (z17) {
                iconPreference.O(R.string.bdp);
            } else if (z18) {
                iconPreference.O(R.string.bdr);
            } else if (z19) {
                iconPreference.O(R.string.bdq);
            } else {
                iconPreference.O(R.string.bdo);
            }
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_RECENT_RED_DOT_WILL_SHOW_ID_INT, 0)).intValue();
            int iIntValue2 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_RECENT_RED_DOT_DID_SHOW_ID_INT, 0)).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSnsPrivacyUI", "willShowRecentRedCodeId  %d, currentRecentRedCodeId %d", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            if (iIntValue > iIntValue2) {
                iconPreference.i0(0);
            } else {
                iconPreference.i0(8);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151259e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public com.tencent.mm.ui.base.preference.h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.bt;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            r7 = this;
            r0 = 2131775615(0x7f10507f, float:1.918268E38)
            r7.setMMTitle(r0)
            com.tencent.mm.plugin.setting.ui.setting.gl r0 = new com.tencent.mm.plugin.setting.ui.setting.gl
            r0.<init>(r7)
            r7.setBackBtn(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "init function status: "
            r0.<init>(r1)
            int r1 = r7.f151260f
            java.lang.String r1 = java.lang.Integer.toBinaryString(r1)
            r0.append(r1)
            java.lang.String r1 = "extStatus: "
            r0.append(r1)
            long r1 = r7.f151261g
            java.lang.String r1 = java.lang.Long.toBinaryString(r1)
            r0.append(r1)
            java.lang.String r1 = " FinderSetting: "
            r0.append(r1)
            long r1 = r7.f151262h
            java.lang.String r1 = java.lang.Long.toBinaryString(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.SettingsSnsPrivacyUI"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            r1 = 335873(0x52001, float:4.70658E-40)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r0.l(r1, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L89
            cw3.m0 r0 = cw3.q0.f()
            com.tencent.mm.plugin.sns.storage.m2 r0 = (com.tencent.mm.plugin.sns.storage.m2) r0
            r0.getClass()
            java.lang.String r4 = "isSnsTagExits"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            android.database.Cursor r0 = r0.R0()
            if (r0 == 0) goto L7e
            int r6 = r0.getCount()
            r0.close()
            goto L7f
        L7e:
            r6 = r3
        L7f:
            if (r6 <= 0) goto L83
            r0 = r1
            goto L84
        L83:
            r0 = r3
        L84:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            if (r0 != 0) goto L92
        L89:
            com.tencent.mm.ui.base.preference.r r0 = r7.f151259e
            java.lang.String r4 = "edit_timeline_group"
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r4, r1)
        L92:
            boolean r0 = nt0.b2.X()
            if (r0 == 0) goto La9
            java.lang.Class<l44.a0> r0 = l44.a0.class
            bv4.m r0 = bv4.n0.c(r0)
            l44.a0 r0 = (l44.a0) r0
            boolean r0 = r0.isTeenMode()
            if (r0 == 0) goto La9
            r7.f151270s = r3
            goto Lc4
        La9:
            java.lang.Class<eo4.e> r0 = eo4.e.class
            wg0.a r0 = rg0.j1.s(r0)
            eo4.e r0 = (eo4.e) r0
            com.tencent.mm.plugin.zero.a r0 = (com.tencent.mm.plugin.zero.a) r0
            ho.j r0 = r0.b()
            java.lang.String r4 = "ForbidSnsStranger"
            int r0 = r0.b(r4, r3)
            if (r0 != 0) goto Lc1
            r0 = r1
            goto Lc2
        Lc1:
            r0 = r3
        Lc2:
            r7.f151270s = r0
        Lc4:
            boolean r0 = r7.f151270s
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "showStranger:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
            boolean r0 = r7.f151270s
            java.lang.String r2 = "timeline_stranger_show"
            if (r0 == 0) goto Le3
            com.tencent.mm.ui.base.preference.r r0 = r7.f151259e
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r2, r3)
            goto Lea
        Le3:
            com.tencent.mm.ui.base.preference.r r0 = r7.f151259e
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.m(r2, r1)
        Lea:
            com.tencent.mm.ui.base.preference.r r0 = r7.f151259e
            com.tencent.mm.ui.base.preference.h0 r0 = (com.tencent.mm.ui.base.preference.h0) r0
            r0.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsSnsPrivacyUI.initView():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151259e = getPreferenceScreen();
        this.f151260f = nt0.w1.q();
        this.f151261g = nt0.w1.k();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        this.f151262h = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L);
        this.f151264m = nt0.w1.s();
        this.f151272u = getIntent().getIntExtra("enter_scene", 0);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.u().d().w(7, Integer.valueOf(this.f151260f));
        rg0.j1.u().d().w(147457, Long.valueOf(this.f151261g));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, Long.valueOf(this.f151262h));
        HashMap map = this.f151263i;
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
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSnsPrivacyUI", str + " item has been clicked!", null);
        getDefaultSharedPreferences();
        if (str.equals("timline_outside_permiss")) {
            Intent intent = new Intent();
            intent.putExtra("k_sns_tag_id", 4L);
            intent.putExtra("k_sns_from_settings_about_sns", 1);
            intent.addFlags(268435456);
            intent.setClassName(this, "com.tencent.mm.ui.contact.privacy.SnsTagDetailUI");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (str.equals("edit_timeline_group")) {
            oq4.l.h(this, "sns", ".ui.SnsTagPartlyUI");
        } else if (str.equals("timeline_black_permiss")) {
            Intent intent2 = new Intent();
            intent2.putExtra("k_sns_tag_id", 5L);
            intent2.putExtra("k_sns_from_settings_about_sns", 2);
            intent2.putExtra("k_tag_detail_sns_block_scene", 8);
            intent2.addFlags(268435456);
            intent2.setClassName(this, "com.tencent.mm.ui.contact.privacy.SnsTagDetailUI");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSnsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (str.equals("timeline_stranger_show")) {
            this.f151265n = !this.f151265n;
            if (cw3.q0.c() != null) {
                ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).o2(this.f151264m, this.f151265n);
            }
            if (cw3.q0.c() != null) {
                fy5 fy5VarD1 = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).d1(this.f151264m, this.f151265n);
                ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).i2(this.f151264m, fy5VarD1);
                if (fy5VarD1 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsSnsPrivacyUI", "userinfo in null !", null);
                    return false;
                }
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(51, fy5VarD1));
            }
        } else if (str.equals("timeline_recent_show_select")) {
            fy5 fy5Var = new fy5();
            if (cw3.q0.c() != null) {
                fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(this.f151264m);
            }
            if (fy5Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsSnsPrivacyUI", "userinfo is null", null);
            } else {
                int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_RECENT_RED_DOT_WILL_SHOW_ID_INT, 0)).intValue();
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_RECENT_RED_DOT_DID_SHOW_ID_INT;
                if (iIntValue > ((Integer) r2VarD.m(y2Var, 0)).intValue()) {
                    rg0.j1.u().d().x(y2Var, Integer.valueOf(iIntValue));
                    N6();
                }
                AppCompatActivity context = getContext();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198339w = c05.b.a(context).getString(R.string.sg);
                aVar.f198315a = c05.b.a(context).getString(R.string.bdn);
                View viewInflate = View.inflate(getContext(), R.layout.bxx, null);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.nua);
                View.OnClickListener flVar = new fl(this, linearLayout);
                M6(linearLayout, R.string.bdp, 1, this.f151266o, flVar);
                M6(linearLayout, R.string.bdq, 3, this.f151269r, flVar);
                M6(linearLayout, R.string.bdr, 0, this.f151267p, flVar);
                M6(linearLayout, R.string.bdo, 2, (this.f151266o || this.f151267p || this.f151269r) ? false : true, flVar);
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
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f151260f = nt0.w1.q();
        this.f151261g = nt0.w1.k();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        this.f151262h = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L);
        N6();
        if (this.f151271t) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("need_matte_high_light_item");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            int iO = ((com.tencent.mm.ui.base.preference.h0) this.f151259e).o(stringExtra);
            setSelection(iO - 3);
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new dl(this, iO), 10L);
        }
        this.f151271t = true;
    }
}
