package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.autogen.mmdata.rpt.DiscoverViewEntranceSettingStruct;

/* loaded from: classes9.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SettingManageFindMoreDetailUI f152026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(SettingManageFindMoreDetailUI settingManageFindMoreDetailUI) {
        super(1);
        this.f152026d = settingManageFindMoreDetailUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q4 q4Var = SettingManageFindMoreDetailUI.f150833x;
        SettingManageFindMoreDetailUI settingManageFindMoreDetailUI = this.f152026d;
        settingManageFindMoreDetailUI.getClass();
        if (com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryNearbyLiveFriendsPerson.k(settingManageFindMoreDetailUI, null)) {
            settingManageFindMoreDetailUI.S6(zBooleanValue, 512);
            long j16 = zBooleanValue ? 1L : 0L;
            DiscoverViewEntranceSettingStruct discoverViewEntranceSettingStruct = new DiscoverViewEntranceSettingStruct();
            discoverViewEntranceSettingStruct.f53106d = 12L;
            discoverViewEntranceSettingStruct.f53107e = j16;
            discoverViewEntranceSettingStruct.f53108f = 1L;
            discoverViewEntranceSettingStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("FindMoreSettingReport", "reportSwitch " + discoverViewEntranceSettingStruct.n(), null);
        }
        settingManageFindMoreDetailUI.f150836g = zBooleanValue;
        mp3.b.f306139a.c(zBooleanValue, settingManageFindMoreDetailUI.f150848v, 3L);
        return oh5.f0.f319900a;
    }
}
