package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class sf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f122072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f122073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderSettingInfoUI f122074f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(CheckBoxPreference checkBoxPreference, boolean z16, FinderSettingInfoUI finderSettingInfoUI) {
        super(0);
        this.f122072d = checkBoxPreference;
        this.f122073e = z16;
        this.f122074f = finderSettingInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f122072d.W(!this.f122073e);
        FinderSettingInfoUI finderSettingInfoUI = this.f122074f;
        tw4.u7.makeText(finderSettingInfoUI, finderSettingInfoUI.getString(R.string.f0r), 0).show();
        ((com.tencent.mm.ui.base.preference.h0) finderSettingInfoUI.getPreferenceScreen()).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
