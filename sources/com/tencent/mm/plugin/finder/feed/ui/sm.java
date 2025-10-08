package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class sm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI31 f104731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f104732e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm(OccupyFinderUI31 occupyFinderUI31, Boolean bool) {
        super(0);
        this.f104731d = occupyFinderUI31;
        this.f104732e = bool;
    }

    @Override // di5.a
    public Object invoke() {
        OccupyFinderUI31 occupyFinderUI31 = this.f104731d;
        CheckBoxPreference checkBoxPreference = occupyFinderUI31.f103873e;
        kotlin.jvm.internal.o.d(checkBoxPreference);
        kotlin.jvm.internal.o.d(this.f104732e);
        checkBoxPreference.W(!r2.booleanValue());
        ((com.tencent.mm.ui.base.preference.h0) occupyFinderUI31.getPreferenceScreen()).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
