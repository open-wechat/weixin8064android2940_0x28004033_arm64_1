package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;

/* loaded from: classes4.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineSettingUI f88718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        super(0);
        this.f88718d = bizTimeLineSettingUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = this.f88718d.getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("biz_msg_my_my_biz_setting_title");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.PreferenceTitleCategory");
        return (PreferenceTitleCategory) preferenceH;
    }
}
