package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Intent;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderAccountManagent;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI28;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI29;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.widget.pref.FinderInteractPreference;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.aa2;
import wq4.ka2;
import wq4.mc2;
import wq4.r14;
import wq4.ta2;
import wq4.ti2;
import wq4.v92;

/* loaded from: classes9.dex */
public final class m2 {

    /* renamed from: a */
    public final Activity f121798a;

    /* renamed from: b */
    public final com.tencent.mm.ui.base.preference.r f121799b;

    /* renamed from: c */
    public ti2 f121800c;

    /* renamed from: d */
    public String f121801d;

    /* renamed from: e */
    public qp2.f f121802e;

    /* renamed from: f */
    public wq4.d1 f121803f;

    /* renamed from: g */
    public final pp2.xa f121804g;

    /* renamed from: h */
    public final pp2.xa f121805h;

    /* renamed from: i */
    public final pp2.xa f121806i;

    /* renamed from: j */
    public final pp2.xa f121807j;

    /* renamed from: k */
    public final i2 f121808k;

    public m2(Activity context, com.tencent.mm.ui.base.preference.r preferenceScreen) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(preferenceScreen, "preferenceScreen");
        this.f121798a = context;
        this.f121799b = preferenceScreen;
        this.f121801d = "";
        this.f121804g = new k2(this);
        this.f121805h = new l2(this);
        this.f121806i = new j2(this);
        this.f121807j = new h2(this);
        this.f121808k = new i2(this);
    }

    public final String a(Integer num) {
        Activity activity = this.f121798a;
        if (num != null && num.intValue() == 3) {
            String string = activity.getString(R.string.mhs);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 2)) {
            String string2 = activity.getString(R.string.lth);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (j42.r.b()) {
            String string3 = activity.getString(R.string.ltk);
            kotlin.jvm.internal.o.d(string3);
            return string3;
        }
        String string4 = activity.getString(R.string.ltj);
        kotlin.jvm.internal.o.d(string4);
        return string4;
    }

    public final void b() {
        boolean zG = j42.r.g();
        com.tencent.mm.ui.base.preference.r rVar = this.f121799b;
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) rVar).h("checkbox_preference_send_comment_and_bullet");
        FinderInteractPreference finderInteractPreference = preferenceH instanceof FinderInteractPreference ? (FinderInteractPreference) preferenceH : null;
        if (finderInteractPreference != null) {
            q12.b bVarT = k12.a.T(k12.b.f285577e, this.f121801d, false, 2, null);
            g(zG, bVarT != null ? Integer.valueOf(bVarT.D0().getInteger(48)) : null, finderInteractPreference);
        }
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) rVar).h("checkbox_preference_say_hi");
        FinderInteractPreference finderInteractPreference2 = preferenceH2 instanceof FinderInteractPreference ? (FinderInteractPreference) preferenceH2 : null;
        if (finderInteractPreference2 != null) {
            q12.b bVarT2 = k12.a.T(k12.b.f285577e, this.f121801d, false, 2, null);
            g(zG, bVarT2 != null ? Integer.valueOf(bVarT2.D0().getInteger(49)) : null, finderInteractPreference2);
        }
    }

    public final void c() {
        Activity activity = this.f121798a;
        Intent intent = activity.getIntent();
        String stringExtra = intent.getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f121801d = stringExtra;
        if (stringExtra.length() == 0) {
            this.f121801d = np2.c.e(activity);
        }
        ti2 ti2Var = new ti2();
        byte[] byteArrayExtra = intent.getByteArrayExtra("privacy_settings");
        if (byteArrayExtra == null) {
            ti2Var = null;
        } else {
            try {
                ti2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f121800c = ti2Var;
        com.tencent.mm.ui.base.preference.r rVar = this.f121799b;
        ((com.tencent.mm.ui.base.preference.h0) rVar).m("settings_show_my_finder", true);
        ((com.tencent.mm.ui.base.preference.h0) rVar).m("checkbox_preference_one", true);
        ((com.tencent.mm.ui.base.preference.h0) rVar).m("settings_recommend_info", true);
    }

    public final void d(int i16, int i17, Intent intent) {
        int i18;
        if (intent == null || i17 != -1) {
            return;
        }
        if (i16 != 10) {
            if (i16 != 11) {
                return;
            }
            int intExtra = intent.getIntExtra("key_output_interact", 2);
            int intExtra2 = intent.getIntExtra("key_interact_scene", 0);
            f();
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0.f286042e.w(intExtra, intExtra2, this.f121807j, this.f121801d);
            return;
        }
        int intExtra3 = intent.getIntExtra("Ktag_range_index", 0);
        mc2 mc2Var = new mc2();
        if (intExtra3 == 0) {
            mc2Var.set(0, 0);
            i18 = 2;
        } else if (intExtra3 != 1) {
            if (intExtra3 == 3) {
                boolean booleanExtra = intent.getBooleanExtra("Kexclude_all_friends", false);
                String stringExtra = intent.getStringExtra("Kother_user_name_list");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                if (booleanExtra) {
                    mc2Var.set(0, 1);
                } else {
                    mc2Var.set(0, 2);
                }
                LinkedList linkedList = new LinkedList();
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
                if (stringArrayListExtra != null) {
                    linkedList.addAll(stringArrayListExtra);
                }
                mc2Var.set(1, linkedList);
                if (stringExtra.length() > 0) {
                    LinkedList linkedList2 = new LinkedList();
                    ph5.h0.v(linkedList2, new wk5.t(",").e(stringExtra, 0).toArray(new String[0]));
                    mc2Var.set(2, linkedList2);
                }
            } else if (intExtra3 == 6) {
                mc2Var.set(0, 3);
                i18 = 4;
            }
            i18 = 3;
        } else {
            mc2Var.set(0, 0);
            i18 = 1;
        }
        if (mc2Var.getInteger(0) == 2 && mc2Var.getList(1).isEmpty() && mc2Var.getList(2).isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "setNotRecommendInfo:no label", null);
            return;
        }
        boolean zB = j42.r.b();
        q12.b bVarT = k12.a.T(k12.b.f285577e, this.f121801d, false, 2, null);
        mc2 mc2Var2 = bVarT != null ? (mc2) bVarT.D0().getCustom(38) : null;
        boolean z16 = (!(i18 == 1 && zB) && (i18 != 2 || zB)) || !(mc2Var2 == null || mc2Var2.getInteger(0) == 0);
        if (i18 == 3 && !zB && mc2Var2 != null && mc2Var2.getInteger(0) == mc2Var.getInteger(0) && mc2Var2.getList(1).size() == mc2Var.getList(1).size()) {
            LinkedList list = mc2Var2.getList(1);
            LinkedList list2 = mc2Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getLabel_id(...)");
            if (list.containsAll(list2) && mc2Var2.getList(2).size() == mc2Var.getList(2).size()) {
                LinkedList list3 = mc2Var2.getList(2);
                LinkedList list4 = mc2Var.getList(2);
                kotlin.jvm.internal.o.f(list4, "getUsername(...)");
                if (list3.containsAll(list4)) {
                    z16 = false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "setNotRecommendInfo:type %d labelSize %d nameSize %d switch %d oldPrivate %b", Integer.valueOf(mc2Var.getInteger(0)), Integer.valueOf(mc2Var.getList(1).size()), Integer.valueOf(mc2Var.getList(2).size()), Integer.valueOf(i18), Boolean.valueOf(zB));
        if (z16) {
            f();
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0 q0Var = k32.q0.f286042e;
            pp2.xa xaVar = this.f121806i;
            String str = this.f121801d;
            q0Var.getClass();
            ta2 ta2Var = new ta2();
            ta2Var.set(15, Integer.valueOf(i18));
            ta2Var.set(25, mc2Var);
            if (str != null) {
                k32.u0.b(q0Var, str, ta2Var, xaVar, false, false, 24, null);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean e(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        int i16;
        Intent intentPutExtra;
        mc2 mc2Var;
        boolean zV;
        kotlin.jvm.internal.o.d(preference);
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "click " + str, null);
        if (str == null) {
            return true;
        }
        int iHashCode = str.hashCode();
        Activity context = this.f121798a;
        com.tencent.mm.ui.base.preference.r rVar2 = this.f121799b;
        switch (iHashCode) {
            case -2022995907:
                if (str.equals("checkbox_preference_say_hi")) {
                    Intent intent = new Intent();
                    q12.b bVarT = k12.a.T(k12.b.f285577e, this.f121801d, false, 2, null);
                    intent.putExtra("key_input_interact", bVarT != null ? Integer.valueOf(bVarT.D0().getInteger(49)) : null);
                    intent.setClass(context, OccupyFinderUI28.class);
                    Activity activity = this.f121798a;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(11);
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCommonSetting", "handleInteractSayHi", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    break;
                }
                break;
            case -1738608258:
                if (str.equals("finder_mini_app_reference")) {
                    Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("finder_mini_app_reference");
                    CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
                    if (checkBoxPreference != null) {
                        boolean zV2 = checkBoxPreference.V();
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "onMiniAppReferenceClick: isEnableMiniAppReference=" + zV2, null);
                        b32.g gVar = b32.h.f11556a;
                        b32.s1 s1VarB = gVar.b(this.f121801d);
                        long j16 = s1VarB != null ? s1VarB.field_additionalFlag : 0L;
                        long j17 = checkBoxPreference.V() ? j16 & (-17) : j16 | 16;
                        if (s1VarB != null) {
                            s1VarB.field_additionalFlag = j17;
                            gVar.o(s1VarB);
                        }
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.q0 q0Var = k32.q0.f286042e;
                        String str2 = this.f121801d;
                        q0Var.getClass();
                        ta2 ta2Var = new ta2();
                        ta2Var.set(24, Integer.valueOf(zV2 ? 1 : 2));
                        if (str2 != null) {
                            k32.u0.b(q0Var, str2, ta2Var, null, false, false, 24, null);
                            break;
                        }
                    }
                }
                break;
            case -1266260301:
                if (str.equals("settings_protect")) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).He(context, null);
                    break;
                }
                break;
            case -1263296893:
                if (str.equals("save_edited_media_switch")) {
                    bv4.m mVarC = bv4.n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ap.i iVar = (ap.i) mVarC;
                    boolean z16 = !ap.n0.b(iVar);
                    com.tencent.mm.sdk.platformtools.r4 r4Var = iVar.f8372f.f17276b;
                    if (r4Var != null) {
                        r4Var.C("KEY_FINDER_SAVE_EDITED_MEDIA_SWITCH", z16);
                    }
                    Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("save_edited_media_switch");
                    CheckBoxPreference checkBoxPreference2 = preferenceH2 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH2 : null;
                    if (checkBoxPreference2 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "onSaveEditedMediaSwitchClick: isEnable=" + checkBoxPreference2.V() + " isSave:" + z16, null);
                        break;
                    }
                }
                break;
            case -954553875:
                if (str.equals("settings_recommend_info")) {
                    Intent className = new Intent().setClassName(context, "com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI26");
                    kotlin.jvm.internal.o.f(className, "setClassName(...)");
                    q12.b bVarT2 = k12.a.T(k12.b.f285577e, this.f121801d, false, 2, null);
                    if (bVarT2 == null || (mc2Var = (mc2) bVarT2.D0().getCustom(38)) == null) {
                        i16 = 0;
                        intentPutExtra = null;
                    } else {
                        ArrayList<String> arrayList2 = new ArrayList<>();
                        LinkedList list = mc2Var.getList(1);
                        if (list != null) {
                            arrayList2.addAll(list);
                        }
                        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(mc2Var.getList(2), ",");
                        int integer = mc2Var.getInteger(0);
                        if (integer != 1) {
                            if (integer != 2) {
                                i16 = integer != 3 ? j42.r.b() ? 1 : 0 : 6;
                            }
                            className.putStringArrayListExtra("label_id", arrayList2);
                            intentPutExtra = className.putExtra("Kother_user_name_list", strC1);
                        } else {
                            className.putExtra("Kexclude_all_friends", true);
                        }
                        i16 = 3;
                        className.putStringArrayListExtra("label_id", arrayList2);
                        intentPutExtra = className.putExtra("Kother_user_name_list", strC1);
                    }
                    if (intentPutExtra == null && j42.r.b()) {
                        i16 = 1;
                    }
                    className.putExtra("KLabel_range_index", i16);
                    className.putExtra("Kis_from_finder", true);
                    className.putExtra("k_show_private", true);
                    className.putExtra("k_show_include", false);
                    className.putExtra("k_sns_label_ui_style", 0);
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    className.putExtra("key_to_comment_scene", com.tencent.mm.plugin.appbrand.jsapi.yd.CTRL_INDEX);
                    className.putExtra("key_click_tab_context_id", jzVar != null ? jzVar.f126836q : null);
                    className.putExtra("key_context_id", jzVar != null ? jzVar.f126832o : null);
                    Activity activity2 = this.f121798a;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(10);
                    arrayList3.add(className);
                    Collections.reverse(arrayList3);
                    ie0.a.k(activity2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCommonSetting", "handleSetNotRecommendInfo", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                    oh5.l[] lVarArr = new oh5.l[4];
                    lVarArr[0] = new oh5.l("view_id", "watch_account_content_setting");
                    lVarArr[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
                    lVarArr[2] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
                    lVarArr[3] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
                    ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
                    break;
                }
                break;
            case -421449683:
                if (str.equals("feed_reproduction")) {
                    Preference preferenceH3 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("feed_reproduction");
                    CheckBoxPreference checkBoxPreference3 = preferenceH3 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH3 : null;
                    if (checkBoxPreference3 != null) {
                        boolean zV3 = checkBoxPreference3.V();
                        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jc(3, zV3 ? 1 : 2);
                        k12.b bVar = k12.b.f285577e;
                        q12.b bVarT3 = k12.a.T(bVar, this.f121801d, false, 2, null);
                        int i17 = bVarT3 != null ? bVarT3.field_extFlag : 0;
                        int i18 = zV3 ? i17 & (-257) : i17 | 256;
                        q12.c cVar = new q12.c(this.f121801d);
                        cVar.field_extFlag = i18;
                        bVar.P2(cVar, q12.j.f332234p);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.f fVar = k32.f.f285999e;
                        fVar.getClass();
                        v92 v92Var = new v92();
                        v92Var.set(0, Integer.valueOf(!zV3 ? 1 : 0));
                        k32.u0.r(fVar, v92Var, null, false, false, null, null, 60, null);
                        break;
                    }
                }
                break;
            case -415165035:
                if (str.equals("account_management")) {
                    Intent intent2 = new Intent();
                    bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    fk2.f3.Mc((fk2.f3) mVarC2, this.f121798a, 10L, 1L, false, 0, 0, null, 120, null);
                    wq4.d1 d1Var = this.f121803f;
                    if (d1Var != null) {
                        int i19 = FinderAccountManagent.f103333h;
                        intent2.putExtra("ACCOUNT_EXTRA_CONFIG", d1Var.toByteArray());
                        intent2.putExtra("ACCOUNT_USERNAME", this.f121801d);
                        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).da(context, intent2);
                        break;
                    }
                }
                break;
            case 197211010:
                if (str.equals("settings_personal_info_export")) {
                    Intent intent3 = new Intent();
                    ti2 ti2Var = this.f121800c;
                    intent3.putExtra("rawUrl", ti2Var != null ? ti2Var.getString(0) : null);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
                    break;
                }
                break;
            case 541151233:
                if (str.equals("settings_blacklist")) {
                    bv4.m mVarC3 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    kotlin.jvm.internal.o.g(context, "context");
                    Intent intent4 = new Intent();
                    intent4.setClass(context, FinderBlackListUI.class);
                    np2.c.c(context, intent4);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(intent4);
                    Collections.reverse(arrayList4);
                    ie0.a.d(context, arrayList4.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterBlackListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterBlackListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    break;
                }
                break;
            case 604599027:
                if (str.equals("settings_show_my_finder")) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WXPROFILE_ENTRY_EDU_INT_SYNC, 1);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WXPROFILE_ENTRY_EDU2_INT_SYNC, 1);
                    bv4.m mVarC4 = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                    fk2.f3.Mc((fk2.f3) mVarC4, this.f121798a, 12L, 1L, false, 0, 0, null, 120, null);
                    Preference preferenceH4 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("settings_show_my_finder");
                    CheckBoxPreference checkBoxPreference4 = preferenceH4 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH4 : null;
                    if (checkBoxPreference4 != null) {
                        boolean zV4 = checkBoxPreference4.V();
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        kotlin.jvm.internal.o.g(context, "context");
                        q12.b bVarT4 = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
                        if (zV4 != (((bVarT4 != null ? bVarT4.field_extFlag : 0) & 262144) != 0)) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "change isShowAtWxProfile, now:" + zV4, null);
                            f();
                            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                            k32.q0.f286042e.y(zV4, this.f121804g, this.f121801d);
                            break;
                        }
                    }
                }
                break;
            case 622179821:
                if (str.equals("settings_message_mute")) {
                    Preference preferenceH5 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("settings_message_mute");
                    CheckBoxPreference checkBoxPreference5 = preferenceH5 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH5 : null;
                    if (checkBoxPreference5 != null) {
                        boolean zV5 = checkBoxPreference5.V();
                        k12.b bVar2 = k12.b.f285577e;
                        q12.b bVarT5 = k12.a.T(bVar2, this.f121801d, false, 2, null);
                        int i26 = bVarT5 != null ? bVarT5.field_extFlag : 0;
                        int i27 = zV5 ? i26 | 64 : i26 & (-65);
                        q12.c cVar2 = new q12.c(this.f121801d);
                        cVar2.field_extFlag = i27;
                        bVar2.P2(cVar2, q12.j.f332234p);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.k kVar = k32.k.f286022e;
                        kVar.getClass();
                        ka2 ka2Var = new ka2();
                        ka2Var.set(0, Integer.valueOf(zV5 ? 1 : 0));
                        k32.u0.r(kVar, ka2Var, null, false, false, null, null, 60, null);
                        break;
                    }
                }
                break;
            case 938882809:
                if (str.equals("checkbox_preference_send_comment_and_bullet")) {
                    Intent intent5 = new Intent();
                    q12.b bVarT6 = k12.a.T(k12.b.f285577e, this.f121801d, false, 2, null);
                    intent5.putExtra("key_input_interact", bVarT6 != null ? Integer.valueOf(bVarT6.D0().getInteger(48)) : null);
                    intent5.setClass(context, OccupyFinderUI29.class);
                    Activity activity3 = this.f121798a;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList5.add(11);
                    arrayList5.add(intent5);
                    Collections.reverse(arrayList5);
                    ie0.a.k(activity3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCommonSetting", "handleInteractSendCommentAndBullet", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    break;
                }
                break;
            case 1359920353:
                if (str.equals("material_poi_switch")) {
                    f();
                    Preference preferenceH6 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("material_poi_switch");
                    CheckBoxPreference checkBoxPreference6 = preferenceH6 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH6 : null;
                    if (checkBoxPreference6 != null) {
                        boolean zV6 = checkBoxPreference6.V();
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.q0.f286042e.t(zV6, this.f121808k, this.f121801d);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "onMaterialPoiSwitchClick: isEnable=" + zV6, null);
                        ((fc3.n0) ((f60.x) bv4.n0.c(f60.x.class))).ya("view_clk", null, ph5.c1.j(new oh5.l("view_id", "grant_position_info_purview"), new oh5.l("my_finder_username", this.f121801d), new oh5.l("purview_switch", Integer.valueOf(zV6 ? 1 : 0))), false);
                        break;
                    }
                }
                break;
            case 1478826890:
                if (str.equals("settings_not_recommend_friends")) {
                    Preference preferenceH7 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("settings_not_recommend_friends");
                    CheckBoxPreference checkBoxPreference7 = preferenceH7 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH7 : null;
                    if (checkBoxPreference7 != null) {
                        boolean zV7 = checkBoxPreference7.V();
                        k12.b bVar3 = k12.b.f285577e;
                        q12.b bVarT7 = k12.a.T(bVar3, this.f121801d, false, 2, null);
                        int i28 = bVarT7 != null ? bVarT7.field_extFlag : 0;
                        int i29 = zV7 ? i28 | 1073741824 : i28 & (-1073741825);
                        q12.c cVar3 = new q12.c(this.f121801d);
                        cVar3.field_extFlag = i29;
                        bVar3.P2(cVar3, q12.j.f332234p);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.t tVar = k32.t.f286054e;
                        tVar.getClass();
                        aa2 aa2Var = new aa2();
                        aa2Var.set(0, Integer.valueOf(zV7 ? 1 : 0));
                        k32.u0.r(tVar, aa2Var, null, false, false, null, null, 60, null);
                        break;
                    }
                }
                break;
            case 1483581694:
                if (str.equals("checkbox_preference_one")) {
                    Preference preferenceH8 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("checkbox_preference_one");
                    CheckBoxPreference checkBoxPreference8 = preferenceH8 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH8 : null;
                    if (checkBoxPreference8 != null && (zV = checkBoxPreference8.V()) != j42.r.b()) {
                        f();
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.q0 q0Var2 = k32.q0.f286042e;
                        int i36 = zV ? 1 : 2;
                        pp2.xa xaVar = this.f121805h;
                        q0Var2.getClass();
                        ta2 ta2Var2 = new ta2();
                        ta2Var2.set(15, Integer.valueOf(i36));
                        k32.u0.r(q0Var2, ta2Var2, xaVar, false, false, null, null, 60, null);
                        break;
                    }
                }
                break;
            case 1678508736:
                if (str.equals("new_life_pic_content")) {
                    Preference preferenceH9 = ((com.tencent.mm.ui.base.preference.h0) rVar2).h("new_life_pic_content");
                    CheckBoxPreference checkBoxPreference9 = preferenceH9 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH9 : null;
                    if (checkBoxPreference9 != null) {
                        boolean zV8 = checkBoxPreference9.V();
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "onNewLifePicContentReferenceClick: isEnable=" + zV8, null);
                        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ob(yt4.h0.IMAGE_CONTENT_DATA.f439632d, yt4.g0.P.f439616d, zV8);
                        ((fc3.n0) ((f60.x) bv4.n0.c(f60.x.class))).ya("view_clk", null, ph5.c1.j(new oh5.l("view_id", "grant_picture_info_purview"), new oh5.l("my_finder_username", this.f121801d), new oh5.l("purview_switch", Integer.valueOf(zV8 ? 1 : 0))), false);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    public final void f() {
        qp2.f fVar = this.f121802e;
        if (fVar != null) {
            fVar.b();
        }
        qp2.c cVar = qp2.f.f338740d;
        Activity activity = this.f121798a;
        qp2.f fVarA = qp2.c.a(cVar, activity, activity.getString(R.string.zq), 0L, null, 8, null);
        this.f121802e = fVarA;
        fVarA.a();
    }

    public final void g(boolean z16, Integer num, FinderInteractPreference finderInteractPreference) {
        String string;
        Activity activity = this.f121798a;
        if (z16) {
            finderInteractPreference.P(activity.getString(R.string.ltc));
            finderInteractPreference.K = activity.getColor(R.color.k4);
            finderInteractPreference.f186198y = activity.getResources().getColor(R.color.k4, null);
            finderInteractPreference.H(false);
            return;
        }
        if (num != null && num.intValue() == 2) {
            string = activity.getString(R.string.lta);
            kotlin.jvm.internal.o.d(string);
        } else if (num != null && num.intValue() == 3) {
            string = activity.getString(R.string.ltb);
            kotlin.jvm.internal.o.d(string);
        } else if (num != null && num.intValue() == 1) {
            string = activity.getString(R.string.ltc);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = activity.getString(R.string.tj);
            kotlin.jvm.internal.o.d(string);
        }
        finderInteractPreference.P(string);
        finderInteractPreference.K = activity.getColor(R.color.abw);
        finderInteractPreference.f186198y = activity.getResources().getColor(R.color.abw, null);
        finderInteractPreference.H(true);
    }

    public final void h() {
        boolean z16;
        boolean z17;
        String str;
        mc2 mc2Var;
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, this.f121801d, false, 2, null);
        boolean z18 = ((bVarT != null ? bVarT.field_extFlag : 0) & 64) != 0;
        com.tencent.mm.ui.base.preference.r rVar = this.f121799b;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        Preference preferenceH = h0Var.h("settings_message_mute");
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        if (checkBoxPreference != null) {
            checkBoxPreference.W(z18);
            checkBoxPreference.f186195v = false;
        }
        Activity activity = this.f121798a;
        kotlin.jvm.internal.o.g(activity, "<this>");
        q12.b bVarT2 = k12.a.T(bVar, np2.c.e(activity), false, 2, null);
        if (((bVarT2 != null ? bVarT2.D0().getLong(39) : 0L) & 1) != 0) {
            h0Var.m("settings_recommend_info", false);
            boolean zG = j42.r.g();
            Preference preferenceH2 = h0Var.h("settings_recommend_info");
            FinderInteractPreference finderInteractPreference = preferenceH2 instanceof FinderInteractPreference ? (FinderInteractPreference) preferenceH2 : null;
            if (finderInteractPreference != null) {
                finderInteractPreference.f186195v = false;
                if (zG) {
                    finderInteractPreference.P(activity.getString(R.string.ltc));
                    finderInteractPreference.f186198y = activity.getResources().getColor(R.color.k4, null);
                    finderInteractPreference.H(false);
                    finderInteractPreference.K = activity.getColor(R.color.k4);
                } else {
                    q12.b bVarT3 = k12.a.T(bVar, this.f121801d, false, 2, null);
                    finderInteractPreference.P(a((bVarT3 == null || (mc2Var = (mc2) bVarT3.D0().getCustom(38)) == null) ? null : Integer.valueOf(mc2Var.getInteger(0))));
                    finderInteractPreference.f186198y = activity.getResources().getColor(R.color.abw, null);
                    finderInteractPreference.H(true);
                    finderInteractPreference.K = activity.getColor(R.color.abw);
                }
                jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[4];
                lVarArr[0] = new oh5.l("view_id", "watch_account_content_setting");
                lVarArr[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
                lVarArr[2] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
                lVarArr[3] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
                ((kq1.a) vVar).lc("view_exp", ph5.c1.j(lVarArr), 25496);
            }
        }
        q12.b bVarT4 = k12.a.T(bVar, np2.c.e(activity), false, 2, null);
        if (!(((bVarT4 != null ? bVarT4.D0().getLong(39) : 0L) & 2) != 0)) {
            h0Var.m("checkbox_preference_one", false);
            Preference preferenceH3 = h0Var.h("checkbox_preference_one");
            CheckBoxPreference checkBoxPreference2 = preferenceH3 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH3 : null;
            if (checkBoxPreference2 != null) {
                checkBoxPreference2.f186195v = false;
                checkBoxPreference2.W(j42.r.b());
            }
        }
        if (rVar instanceof com.tencent.mm.ui.base.preference.r) {
            com.tencent.mm.plugin.finder.assist.w7 w7Var = com.tencent.mm.plugin.finder.assist.w7.f97164a;
            if (w7Var.c()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "initWxProfileSettingPref", null);
                h0Var.m("settings_show_my_finder", false);
                Preference preferenceH4 = h0Var.h("settings_show_my_finder");
                CheckBoxPreference checkBoxPreference3 = preferenceH4 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH4 : null;
                if (checkBoxPreference3 != null) {
                    g2 g2Var = new g2(activity, true);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    String string = activity.getString(R.string.f5g);
                    ((w90.e) xVar).getClass();
                    SpannableString spannableStringN = com.tencent.mm.pluginsdk.ui.span.a0.n(activity, string, 0.0f);
                    boolean zG2 = j42.r.g();
                    checkBoxPreference3.f186195v = false;
                    if (zG2) {
                        checkBoxPreference3.W(false);
                        checkBoxPreference3.H(false);
                    } else {
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        checkBoxPreference3.W(w7Var.a(activity));
                        String string2 = spannableStringN.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        spannableStringN.setSpan(new com.tencent.mm.plugin.finder.view.rj(string2, activity.getResources().getColor(R.color.a5), activity.getResources().getColor(R.color.Link_Alpha_0_6), false, false, g2Var), 0, spannableStringN.length(), 17);
                    }
                    spannableStringBuilder.append((CharSequence) spannableStringN);
                    checkBoxPreference3.P(spannableStringBuilder);
                    checkBoxPreference3.U = new f2(checkBoxPreference3);
                    z16 = true;
                }
            } else {
                h0Var.m("settings_show_my_finder", true);
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.Mc((fk2.f3) mVarC, this.f121798a, 12L, 2L, false, 0, 0, null, 120, null);
        }
        q12.b bVarT5 = k12.a.T(bVar, this.f121801d, false, 2, null);
        boolean z19 = ((bVarT5 != null ? bVarT5.field_extFlag : 0) & 256) == 0;
        Preference preferenceH5 = h0Var.h("feed_reproduction");
        CheckBoxPreference checkBoxPreference4 = preferenceH5 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH5 : null;
        if (checkBoxPreference4 != null) {
            if (j42.r.g()) {
                checkBoxPreference4.W(false);
                checkBoxPreference4.H(false);
            } else {
                checkBoxPreference4.W(z19);
                checkBoxPreference4.H(true);
            }
            checkBoxPreference4.f186195v = false;
        }
        h0Var.m("finder_mini_app_reference", ((Number) ((o32.g) ((oh5.n) a20.f119314z0).getValue()).p()).intValue() == 0);
        b32.g gVar = b32.h.f11556a;
        b32.s1 s1VarB = gVar.b(this.f121801d);
        boolean z26 = ((s1VarB != null ? s1VarB.field_additionalFlag : 0L) & 16) == 0;
        Preference preferenceH6 = h0Var.h("finder_mini_app_reference");
        CheckBoxPreference checkBoxPreference5 = preferenceH6 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH6 : null;
        if (checkBoxPreference5 != null) {
            if (j42.r.g()) {
                checkBoxPreference5.W(false);
                checkBoxPreference5.H(false);
            } else {
                checkBoxPreference5.W(z26);
                checkBoxPreference5.H(true);
            }
            checkBoxPreference5.f186195v = false;
        }
        h0Var.m("material_poi_switch", false);
        Preference preferenceH7 = h0Var.h("material_poi_switch");
        CheckBoxPreference checkBoxPreference6 = preferenceH7 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH7 : null;
        if (checkBoxPreference6 != null) {
            boolean zC = j42.r.c(gVar.b(this.f121801d));
            if (j42.r.g()) {
                checkBoxPreference6.W(false);
                checkBoxPreference6.H(false);
            } else {
                checkBoxPreference6.W(zC);
                checkBoxPreference6.H(true);
            }
            checkBoxPreference6.f186195v = false;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "[initMaterialPoiSwitch] checked:" + zC, null);
        }
        h0Var.m("new_life_pic_content", true);
        yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
        yt4.h0 h0Var2 = yt4.h0.IMAGE_CONTENT_DATA;
        String str2 = yt4.g0.P.f439616d;
        yt4.e1 e1Var = (yt4.e1) n0Var;
        e1Var.getClass();
        String str3 = h0Var2.f439632d;
        if (str3 == null) {
            str3 = "";
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarCa = e1Var.Ca(str3);
        if (r4VarCa != null) {
            if (str2 == null) {
                str2 = "";
            }
            z17 = r4VarCa.getBoolean(str2, false);
        } else {
            z17 = false;
        }
        Preference preferenceH8 = h0Var.h("new_life_pic_content");
        CheckBoxPreference checkBoxPreference7 = preferenceH8 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH8 : null;
        if (checkBoxPreference7 != null) {
            checkBoxPreference7.W(z17);
            checkBoxPreference7.f186195v = false;
        }
        h0Var.m("settings_not_recommend_friends", true);
        Preference preferenceH9 = h0Var.h("settings_not_recommend_friends");
        CheckBoxPreference checkBoxPreference8 = preferenceH9 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH9 : null;
        if (checkBoxPreference8 != null) {
            q12.b bVarT6 = k12.a.T(bVar, np2.c.e(activity), false, 2, null);
            checkBoxPreference8.W(((bVarT6 != null ? bVarT6.field_extFlag : 0) & 1073741824) != 0);
            checkBoxPreference8.f186195v = false;
        }
        b();
        q12.b bVarT7 = k12.a.T(bVar, this.f121801d, false, 2, null);
        r14 r14VarD0 = bVarT7 != null ? bVarT7.D0() : null;
        wq4.d1 d1Var = r14VarD0 != null ? (wq4.d1) r14VarD0.getCustom(9) : null;
        this.f121803f = d1Var;
        h0Var.m("account_management", !(d1Var != null));
        h0Var.notifyDataSetChanged();
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.K0).getValue()).p()).booleanValue()) {
            Preference preferenceH10 = h0Var.h("settings_protect");
            if (preferenceH10 != null) {
                preferenceH10.P(j42.r.g() ? activity.getString(R.string.ikb) : null);
            }
        } else {
            h0Var.m("settings_protect", true);
        }
        h0Var.m("save_edited_media_switch", false);
        Preference preferenceH11 = h0Var.h("save_edited_media_switch");
        CheckBoxPreference checkBoxPreference9 = preferenceH11 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH11 : null;
        if (checkBoxPreference9 == null) {
            str = null;
        } else {
            bv4.m mVarC2 = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            boolean zB = ap.n0.b((ap.i) mVarC2);
            checkBoxPreference9.W(zB);
            checkBoxPreference9.H(true);
            checkBoxPreference9.f186195v = false;
            str = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "[initSaveEditedMediaSwitch] checked:" + zB, null);
        }
        boolean z27 = !(((Number) a20Var.v().p()).intValue() == 1 && ((Number) ((o32.g) ((oh5.n) a20.f119133n).getValue()).p()).intValue() == 1);
        h0Var.m("settings_message_mute", z27);
        h0Var.m("settings_message_mute_desc", z27);
        h0Var.m("feed_reproduction", !(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_reproduction, 0) == 1));
        ti2 ti2Var = this.f121800c;
        String string3 = ti2Var != null ? ti2Var.getString(0) : str;
        h0Var.m("settings_personal_info_export", string3 == null || string3.length() == 0);
    }
}
