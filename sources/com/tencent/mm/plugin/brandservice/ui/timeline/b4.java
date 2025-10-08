package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes4.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineSettingUI f88686d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        super(0);
        this.f88686d = bizTimeLineSettingUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = this.f88686d.getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("biz_msg_finder_rec_pref");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
        return (CheckBoxPreference) preferenceH;
    }
}
