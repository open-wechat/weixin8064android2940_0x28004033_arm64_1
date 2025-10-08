package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class ig extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CheckBoxPreference f121695d;

    /* renamed from: e */
    public final /* synthetic */ FinderSettingPersonalizedUI f121696e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig(CheckBoxPreference checkBoxPreference, FinderSettingPersonalizedUI finderSettingPersonalizedUI) {
        super(0);
        this.f121695d = checkBoxPreference;
        this.f121696e = finderSettingPersonalizedUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f121695d.W(true);
        ((com.tencent.mm.ui.base.preference.h0) this.f121696e.getPreferenceScreen()).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
