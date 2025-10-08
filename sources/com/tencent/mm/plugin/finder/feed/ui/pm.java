package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class pm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI31 f104638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f104639e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm(OccupyFinderUI31 occupyFinderUI31, CheckBoxPreference checkBoxPreference) {
        super(0);
        this.f104638d = occupyFinderUI31;
        this.f104639e = checkBoxPreference;
    }

    @Override // di5.a
    public Object invoke() {
        OccupyFinderUI31 occupyFinderUI31 = this.f104638d;
        CheckBoxPreference checkBoxPreference = occupyFinderUI31.f103874f;
        kotlin.jvm.internal.o.d(checkBoxPreference);
        checkBoxPreference.W(!this.f104639e.V());
        ((com.tencent.mm.ui.base.preference.h0) occupyFinderUI31.getPreferenceScreen()).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
