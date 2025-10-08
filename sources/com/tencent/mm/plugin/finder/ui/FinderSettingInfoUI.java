package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiAddGuideUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.HeadImgAndNamePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import dl.jx;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.it2;
import wq4.ma2;
import wq4.o70;
import wq4.r14;
import wq4.ta2;
import wq4.ti2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingInfoUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderSettingInfoUI extends MMPreference {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f121081o = 0;

    /* renamed from: f, reason: collision with root package name */
    public b32.s1 f121083f;

    /* renamed from: g, reason: collision with root package name */
    public r14 f121084g;

    /* renamed from: h, reason: collision with root package name */
    public wq4.d1 f121085h;

    /* renamed from: i, reason: collision with root package name */
    public qp2.f f121086i;

    /* renamed from: e, reason: collision with root package name */
    public String f121082e = "";

    /* renamed from: m, reason: collision with root package name */
    public String f121087m = "";

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f121088n = oh5.h.a(new of(this));

    public final boolean M6(Context context) {
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        return ((bVarT != null ? bVarT.field_extFlag : 0) & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0;
    }

    public final void N6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_avatar");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.HeadImgAndNamePreference");
        HeadImgAndNamePreference headImgAndNamePreference = (HeadImgAndNamePreference) preferenceH;
        b32.g gVar = b32.h.f11556a;
        String str = this.f121082e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        b32.s1 s1VarB = gVar.b(str);
        headImgAndNamePreference.S(s1VarB != null ? s1VarB.G0() : null);
        uf ufVar = new uf(s1VarB);
        headImgAndNamePreference.S = ufVar;
        headImgAndNamePreference.Q = true;
        String str2 = this.f121082e;
        headImgAndNamePreference.P = null;
        ImageView imageView = headImgAndNamePreference.L;
        if (imageView != null) {
            ufVar.a(str2, imageView, true);
        } else {
            headImgAndNamePreference.P = str2;
        }
        if (str2 == null) {
            headImgAndNamePreference.R = false;
        } else {
            headImgAndNamePreference.R = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01eb  */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.tencent.mm.ui.base.preference.IconPreference] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6(boolean r28) {
        /*
            Method dump skipped, instructions count: 865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSettingInfoUI.O6(boolean):void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50403am;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1000) {
            if (intent != null ? intent.getBooleanExtra("NEED_REFRESH_AVATAR", false) : false) {
                N6();
                setResult(-1, intent);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        if (jzVar != null) {
            jz.X3(jzVar, 130, 0, null, 6, null);
        }
        String stringExtra = getIntent().getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f121082e = stringExtra;
        if (stringExtra.length() == 0) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f121082e = np2.c.e(context);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInfoUI", "myFinderUser " + this.f121082e, null);
        setMMTitle(R.string.mru);
        setBackBtn(new pf(this));
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_qq_music_switch", true);
        N6();
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderSettingInfoUI)).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 12, 27010);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new qf(((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).J3(), this));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws JSONException {
        r14 r14Var;
        String string;
        ti2 ti2Var;
        r14 r14Var2;
        o70 o70Var;
        oh5.f0 f0Var;
        it2 it2Var;
        b32.s1 s1Var;
        kotlin.jvm.internal.o.d(preference);
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInfoUI", "click " + str, null);
        if (str != null) {
            switch (str.hashCode()) {
                case -2141390579:
                    if (str.equals("account_mile_stone") && (r14Var = this.f121084g) != null && (string = r14Var.getString(44)) != null) {
                        Intent intent = new Intent();
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfProfileActionBarUIC", "url=".concat(string), null);
                        intent.putExtra("rawUrl", string);
                        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
                        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().D("FinderAuthorMilestone", this.f121082e);
                        break;
                    }
                    break;
                case -1799125148:
                    if (str.equals("settings_creator_center")) {
                        Intent intent2 = new Intent();
                        String strD = j42.q0.d(this.f121087m, 3, false, "");
                        this.f121087m = strD;
                        intent2.putExtra("rawUrl", strD);
                        intent2.putExtra("KEY_FINDER_PROCESS_ID", 2);
                        oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent2, null);
                        break;
                    }
                    break;
                case -1298291467:
                    if (str.equals("settings_avatar")) {
                        Intent intent3 = new Intent();
                        intent3.setClass(this, FinderSettingDetailInfoUI.class);
                        intent3.putExtra("finder_username", this.f121082e);
                        AppCompatActivity context = getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        np2.c.c(context, intent3);
                        getContext().startActivityForResult(intent3, 1000);
                        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        fk2.f3.Mc((fk2.f3) mVarC, this, 1L, 1L, false, 0, 0, null, 120, null);
                        break;
                    }
                    break;
                case -1271745684:
                    if (str.equals("settings_privacy")) {
                        Intent intent4 = new Intent();
                        intent4.setClass(this, FinderSettingPrivacyUI.class);
                        wq4.d1 d1Var = this.f121085h;
                        if (d1Var != null && (ti2Var = (ti2) d1Var.getCustom(2)) != null) {
                            intent4.putExtra("privacy_settings", ti2Var.toByteArray());
                        }
                        intent4.putExtra("finder_username", this.f121082e);
                        AppCompatActivity context2 = getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        np2.c.c(context2, intent4);
                        AppCompatActivity context3 = getContext();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent4);
                        Collections.reverse(arrayList);
                        ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSettingInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context3.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context3, "com/tencent/mm/plugin/finder/ui/FinderSettingInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        fk2.f3.Mc((fk2.f3) mVarC2, this, 5L, 1L, false, 0, 0, null, 120, null);
                        break;
                    }
                    break;
                case -874862379:
                    if (str.equals("settings_mp_identity_switch")) {
                        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_mp_identity_switch");
                        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
                        boolean zV = ((CheckBoxPreference) preferenceH).V();
                        AppCompatActivity context4 = getContext();
                        kotlin.jvm.internal.o.f(context4, "getContext(...)");
                        if (zV != M6(context4)) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInfoUI", "change isShowSettingMpIdentitySwitch, now:" + zV, null);
                            qp2.f fVar = this.f121086i;
                            if (fVar != null) {
                                fVar.b();
                            }
                            qp2.c cVar = qp2.f.f338740d;
                            AppCompatActivity context5 = getContext();
                            kotlin.jvm.internal.o.f(context5, "getContext(...)");
                            qp2.f fVarA = qp2.c.a(cVar, context5, getContext().getString(R.string.f46576zq), 500L, null, 8, null);
                            this.f121086i = fVarA;
                            fVarA.a();
                            fk2.p5 p5Var = fk2.p5.f230556a;
                            AppCompatActivity context6 = getContext();
                            kotlin.jvm.internal.o.f(context6, "getContext(...)");
                            jz jzVar = context6 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context6).a(jz.class) : null;
                            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, zV ? "switch_identity_to_bizuin_open" : "switch_identity_to_bizuin_close", 1, null, false, 24, null);
                            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                            k32.q0 q0Var = k32.q0.f286042e;
                            nf nfVar = (nf) ((oh5.n) this.f121088n).getValue();
                            String str2 = this.f121082e;
                            q0Var.getClass();
                            ta2 ta2Var = new ta2();
                            ta2Var.set(21, Integer.valueOf(zV ? 1 : 2));
                            if (str2 != null) {
                                k32.u0.b(q0Var, str2, ta2Var, nfVar, false, false, 24, null);
                                break;
                            }
                        }
                    }
                    break;
                case -843864278:
                    if (str.equals("settings_qrcode")) {
                        Intent intent5 = new Intent();
                        intent5.putExtra("finder_username", this.f121082e);
                        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
                        intent5.setClass(this, FinderSelfQRCodeUI.class);
                        np2.c.c(this, intent5);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent5);
                        Collections.reverse(arrayList2);
                        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterSelfQRCodeUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterSelfQRCodeUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        bv4.m mVarC3 = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                        fk2.f3.Mc((fk2.f3) mVarC3, this, 2L, 1L, false, 0, 0, null, 120, null);
                        break;
                    }
                    break;
                case -604632506:
                    if (str.equals("settings_data") && (r14Var2 = this.f121084g) != null && (o70Var = (o70) r14Var2.getCustom(2)) != null) {
                        if (o70Var.getInteger(1) != 1) {
                            if (o70Var.getInteger(1) == 2) {
                                StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                                String string2 = o70Var.getString(3);
                                jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                                jxVar.f213336a = string2;
                                jxVar.f213337b = o70Var.getString(4);
                                jxVar.f213339d = 1201;
                                startAppBrandUIFromOuterEvent.e();
                                break;
                            }
                        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(o70Var.getString(2))) {
                            Intent intent6 = new Intent();
                            intent6.putExtra("rawUrl", o70Var.getString(2));
                            oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent6, null);
                            break;
                        }
                    }
                    break;
                case -453165519:
                    if (str.equals("settings_qq_music_switch")) {
                        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_qq_music_switch");
                        kotlin.jvm.internal.o.e(preferenceH2, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
                        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preferenceH2;
                        boolean zV2 = checkBoxPreference.V();
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        tf tfVar = new tf(zV2, this, checkBoxPreference);
                        k32.i0 i0Var = k32.i0.f286017e;
                        i0Var.getClass();
                        ma2 ma2Var = new ma2();
                        ma2Var.set(0, Integer.valueOf(zV2 ? 2 : 1));
                        com.tencent.mm.sdk.platformtools.m2.j(k32.i0.f286018f, "modifyShowQQMusic display_optype:" + ma2Var.getInteger(0), null);
                        k32.u0.r(i0Var, ma2Var, tfVar, false, false, null, null, 60, null);
                        break;
                    }
                    break;
                case -415165035:
                    if (str.equals("account_management")) {
                        Intent intent7 = new Intent();
                        bv4.m mVarC4 = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        fk2.f3.Mc((fk2.f3) mVarC4, this, 10L, 1L, false, 0, 0, null, 120, null);
                        wq4.d1 d1Var2 = this.f121085h;
                        if (d1Var2 != null) {
                            intent7.putExtra("ACCOUNT_EXTRA_CONFIG", d1Var2.toByteArray());
                            intent7.putExtra("ACCOUNT_USERNAME", this.f121082e);
                            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).da(this, intent7);
                            break;
                        }
                    }
                    break;
                case 534697006:
                    if (str.equals("settings_poi")) {
                        r14 r14Var3 = this.f121084g;
                        if (r14Var3 == null || (it2Var = (it2) r14Var3.getCustom(14)) == null) {
                            f0Var = null;
                        } else {
                            if (it2Var.getInteger(2) == 1) {
                                getIntent().putExtra("rawUrl", it2Var.getString(4));
                                oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", getIntent(), null);
                            } else if (it2Var.getInteger(0) == 1 && it2Var.getInteger(3) == 1) {
                                bv4.m mVarC5 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                                Intent intent8 = new Intent();
                                intent8.setClass(this, FinderPoiAddGuideUI.class);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(intent8);
                                Collections.reverse(arrayList3);
                                ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiAddGuide", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                startActivity((Intent) arrayList3.get(0));
                                ie0.a.f(this, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiAddGuide", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            } else {
                                Intent intent9 = new Intent();
                                intent9.putExtra("finder_username", this.f121082e);
                                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).vg(this, intent9);
                            }
                            f0Var = oh5.f0.f319900a;
                        }
                        if (f0Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInfoUI", "poi info error", null);
                            break;
                        }
                    }
                    break;
                case 1859623325:
                    if (str.equals("settings_share_my_finder") && (s1Var = this.f121083f) != null) {
                        com.tencent.mm.plugin.finder.assist.r7.v(com.tencent.mm.plugin.finder.assist.r7.f97042a, this, s1Var, null, 4, null);
                        break;
                    }
                    break;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getContentView().post(new rf(this));
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.Mc((fk2.f3) mVarC, this, 1L, 2L, false, 0, 0, null, 120, null);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        fk2.f3.Mc((fk2.f3) mVarC2, this, 2L, 2L, false, 0, 0, null, 120, null);
        bv4.m mVarC3 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        fk2.f3.Mc((fk2.f3) mVarC3, this, 5L, 2L, false, 0, 0, null, 120, null);
        q12.b bVarT = k12.a.T(k12.b.f285577e, this.f121082e, false, 2, null);
        r14 r14VarD0 = bVarT != null ? bVarT.D0() : null;
        this.f121084g = r14VarD0;
        this.f121085h = r14VarD0 != null ? (wq4.d1) r14VarD0.getCustom(9) : null;
        O6(false);
        kotlinx.coroutines.l.d(getLifecycleAsyncScope(), null, null, new mf(this, null), 3, null);
    }
}
