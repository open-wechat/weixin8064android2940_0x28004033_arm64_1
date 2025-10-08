package com.tencent.mm.plugin.profile.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.stubs.logger.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.b2;
import nx0.g0;
import nx0.n0;
import oh5.g;
import oh5.h;
import oh5.n;
import ox0.q1;
import tf3.a0;
import yf3.aa;
import yf3.x9;
import yf3.y9;
import yf3.z9;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/OpenIMKefuProfileSettingUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class OpenIMKefuProfileSettingUI extends MMPreference {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f144978g = 0;

    /* renamed from: e, reason: collision with root package name */
    public a0 f144979e;

    /* renamed from: f, reason: collision with root package name */
    public final g f144980f = h.a(new aa(this));

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50427bb;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Preference preferenceH = ((h0) getPreferenceScreen()).h("openim_kefu_setting_need_report");
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        boolean z16 = false;
        if (checkBoxPreference != null) {
            checkBoxPreference.W(getIntent().getBooleanExtra("need_location_report", false));
            x9 x9Var = x9.f436075d;
            checkBoxPreference.S = x9Var;
            View view = checkBoxPreference.R;
            if (view != null) {
                view.setOnClickListener(x9Var);
            }
        }
        g gVar = this.f144980f;
        String str = (String) ((n) gVar).getValue();
        if (str != null) {
            g0 g0VarB = n0.b(str);
            if (g0VarB != null && Boolean.valueOf(g0VarB.field_hasSetReport).booleanValue()) {
                z16 = true;
            }
            if (!z16) {
                ((h0) getPreferenceScreen()).m("openim_kefu_setting_need_report", true);
                ((h0) getPreferenceScreen()).m("openim_kefu_setting_small_category", true);
            }
        }
        d3 d3VarJ = b2.j((String) ((n) gVar).getValue());
        if (d3VarJ == null) {
            Log.e(MMPreference.TAG, "ContactStorageLogic.getContactWithInit return null? username = %s", (String) ((n) gVar).getValue());
            finish();
        }
        this.f144979e = new a0(this, d3VarJ);
        setMMTitle((CharSequence) getString(R.string.g0m));
        setBackBtn(new y9(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (preference == null) {
            return false;
        }
        if (!o.b(preference.f186190q, "openim_kefu_setting_need_report")) {
            if (!o.b(preference.f186190q, "openim_kefu_setting_recommend")) {
                return false;
            }
            a0 a0Var = this.f144979e;
            if (a0Var != null) {
                a0Var.c();
            }
            return true;
        }
        r3 r3VarG = r3.g(getContext(), getString(R.string.f46576zq), false, 3, null);
        String str = (String) ((n) this.f144980f).getValue();
        CheckBoxPreference checkBoxPreference = preference instanceof CheckBoxPreference ? (CheckBoxPreference) preference : null;
        if (str != null && checkBoxPreference != null) {
            q1 q1Var = q1.f322949a;
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            q1Var.a(context, str, checkBoxPreference.V(), new z9(r3VarG, checkBoxPreference, this, str));
        }
        return true;
    }
}
