package com.tencent.mm.plugin.finder.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.Metadata;
import wq4.iu2;
import wq4.y92;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingMsgUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderSettingMsgUI extends MMPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f121091i = 0;

    /* renamed from: e, reason: collision with root package name */
    public Dialog f121092e;

    /* renamed from: f, reason: collision with root package name */
    public pp2.xa f121093f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f121094g = oh5.h.a(new ag(this));

    /* renamed from: h, reason: collision with root package name */
    public m2 f121095h;

    public final void M6(long j16, int i16) {
        oh5.f0 f0Var;
        if (j16 == 128 || j16 == 256) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            pp2.g8.b(b32.r.f11603a, i16 == 0, j16 == 128 ? 3 : 4, null, 4, null);
            return;
        }
        Dialog dialog = this.f121092e;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f121092e = tw4.e1.P(getContext(), getContext().getString(R.string.f46545yv), getContext().getString(R.string.f46576zq), true, false, bg.f121285d);
        }
        this.f121093f = new cg(this);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String username = np2.c.e(context);
        pp2.xa xaVar = this.f121093f;
        kotlin.jvm.internal.o.g(username, "username");
        k32.j jVar = k32.j.f286019e;
        jVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModMessageRedDot", "modifyMessageRedDotSetting username:".concat(username), null);
        y92 y92Var = new y92();
        y92Var.set(0, Long.valueOf(j16));
        y92Var.set(1, Integer.valueOf(i16));
        k32.u0.b(jVar, username, y92Var, xaVar, false, false, 24, null);
    }

    public final void N6(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingMsgUI", "[updatePreference] key=" + str + " isEnable=" + z16, null);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(str);
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preferenceH;
        checkBoxPreference.W(z16);
        checkBoxPreference.f186195v = false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50405ao;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2 m2Var = this.f121095h;
        if (m2Var != null) {
            m2Var.d(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Dialog dialog = this.f121092e;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.enf);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        kotlin.jvm.internal.o.f(preferenceScreen, "getPreferenceScreen(...)");
        m2 m2Var = new m2(context, preferenceScreen);
        this.f121095h = m2Var;
        m2Var.c();
        setBackBtn(new dg(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        qp2.f fVar;
        super.onDestroy();
        Dialog dialog = this.f121092e;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f121093f = null;
        m2 m2Var = this.f121095h;
        if (m2Var == null || (fVar = m2Var.f121802e) == null) {
            return;
        }
        fVar.b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        m2 m2Var = this.f121095h;
        if (m2Var != null) {
            m2Var.e(rVar, preference);
        }
        kotlin.jvm.internal.o.d(preference);
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingMsgUI", "click " + str, null);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(str);
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        int i16 = 0;
        if (checkBoxPreference != null && checkBoxPreference.V()) {
            i16 = 1;
        }
        int i17 = i16 ^ 1;
        if (str != null) {
            switch (str.hashCode()) {
                case -1253701633:
                    if (str.equals("checkbox_preference_like")) {
                        M6(1L, i17);
                        break;
                    }
                    break;
                case -802775703:
                    if (str.equals("checkbox_preference_wx_comment")) {
                        M6(256L, i17);
                        break;
                    }
                    break;
                case 786619639:
                    if (str.equals("checkbox_preference_comment")) {
                        M6(2L, i17);
                        break;
                    }
                    break;
                case 1601531085:
                    if (str.equals("checkbox_preference_wx_like")) {
                        M6(128L, i17);
                        break;
                    }
                    break;
                case 1912347161:
                    if (str.equals("checkbox_preference_follow")) {
                        M6(4L, i17);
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
        if (((Boolean) ((oh5.n) this.f121094g).getValue()).booleanValue()) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_like", true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_comment", true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_follow", true);
            k12.b bVar = k12.b.f285577e;
            iu2 iu2Var = (iu2) bVar.u1().d().getCustom(17);
            N6("checkbox_preference_wx_like", iu2Var != null ? iu2Var.getBoolean(2) : true);
            iu2 iu2Var2 = (iu2) bVar.u1().d().getCustom(17);
            N6("checkbox_preference_wx_comment", iu2Var2 != null ? iu2Var2.getBoolean(3) : true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_wx_like", true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_wx_comment", true);
            b32.g gVar = b32.h.f11556a;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            b32.s1 s1VarB = gVar.b(np2.c.e(context));
            if (s1VarB != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingMsgUI", "[updateView] username=" + s1VarB.O0() + " messageStatus=" + s1VarB.field_messageStatus, null);
                N6("checkbox_preference_like", (s1VarB.field_messageStatus & 1) != 1);
                N6("checkbox_preference_comment", (s1VarB.field_messageStatus & 2) != 2);
                N6("checkbox_preference_follow", (s1VarB.field_messageStatus & 4) != 4);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
        m2 m2Var = this.f121095h;
        if (m2Var != null) {
            m2Var.h();
        }
    }
}
