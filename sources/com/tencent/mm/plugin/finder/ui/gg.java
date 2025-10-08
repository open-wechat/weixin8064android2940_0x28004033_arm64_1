package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class gg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CheckBoxPreference f121615d;

    /* renamed from: e */
    public final /* synthetic */ FinderSettingPersonalizedUI f121616e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg(CheckBoxPreference checkBoxPreference, FinderSettingPersonalizedUI finderSettingPersonalizedUI) {
        super(0);
        this.f121615d = checkBoxPreference;
        this.f121616e = finderSettingPersonalizedUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f121615d.W(true);
        ((com.tencent.mm.ui.base.preference.h0) this.f121616e.getPreferenceScreen()).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
