package com.tencent.mm.plugin.ringtone.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ringtone.uic.a2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import hm3.h;
import is4.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.o1;
import ph5.q1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/ui/RingtonePrivacyUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-ringtone_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RingtonePrivacyUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public r f149000e;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50433bh;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, o1.a(a2.class));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(a.r(this, R.string.i2x));
        setBackBtn(new h(this));
        r preferenceScreen = getPreferenceScreen();
        o.f(preferenceScreen, "getPreferenceScreen(...)");
        this.f149000e = preferenceScreen;
        Preference preferenceH = ((h0) preferenceScreen).h("recommend_switch");
        o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
        ((CheckBoxPreference) preferenceH).W((((a2) z.f207384a.a(this).a(a2.class)).f149006d & 2048) == 0);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((a2) z.f207384a.a(this).a(a2.class)).B3();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (!o.b(preference != null ? preference.f186190q : null, "recommend_switch")) {
            return false;
        }
        m2.j("MicroMsg.RingtonePrivacyUI", "onRecommendSwitch", null);
        r rVar2 = this.f149000e;
        if (rVar2 == null) {
            o.o("screen");
            throw null;
        }
        Preference preferenceH = ((h0) rVar2).h("recommend_switch");
        o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
        ((a2) z.f207384a.a(this).a(a2.class)).C3(((CheckBoxPreference) preferenceH).V(), 2048L, 80);
        return true;
    }
}
