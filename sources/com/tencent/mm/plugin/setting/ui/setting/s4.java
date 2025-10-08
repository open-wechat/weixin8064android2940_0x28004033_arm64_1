package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.DiscoverViewEntranceSettingStruct;

/* loaded from: classes9.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SettingManageFindMoreDetailUI f151999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(SettingManageFindMoreDetailUI settingManageFindMoreDetailUI) {
        super(1);
        this.f151999d = settingManageFindMoreDetailUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int i16;
        long j16;
        int i17;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SettingManageFindMoreDetailUI settingManageFindMoreDetailUI = this.f151999d;
        settingManageFindMoreDetailUI.f150834e = zBooleanValue;
        String str = settingManageFindMoreDetailUI.f150848v;
        boolean z16 = false;
        if (kotlin.jvm.internal.o.b(str, "settings_sns_switch")) {
            settingManageFindMoreDetailUI.S6(zBooleanValue, 32768);
            i16 = 0;
        } else {
            boolean z17 = true;
            if (kotlin.jvm.internal.o.b(str, "settings_scan_switch")) {
                settingManageFindMoreDetailUI.R6(zBooleanValue, 1048576L, 49);
                i16 = 1;
            } else if (kotlin.jvm.internal.o.b(str, "settings_search_switch")) {
                boolean z18 = settingManageFindMoreDetailUI.f150844r;
                if (z18 && settingManageFindMoreDetailUI.f150847u && zBooleanValue) {
                    yp3.k0.i(settingManageFindMoreDetailUI, 2097152L, new x4(settingManageFindMoreDetailUI, zBooleanValue), new y4(zBooleanValue, settingManageFindMoreDetailUI), 2);
                    i16 = -1;
                } else {
                    i17 = 3;
                    if (z18 && settingManageFindMoreDetailUI.f150847u && !zBooleanValue) {
                        String string = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ijy);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        String string2 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ijx);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        settingManageFindMoreDetailUI.O6(zBooleanValue, 3, string, string2, null, "");
                        i16 = i17;
                        z16 = z17;
                    } else {
                        if (zBooleanValue) {
                            settingManageFindMoreDetailUI.R6(zBooleanValue, 2097152L, 50);
                        } else {
                            ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).aa();
                            settingManageFindMoreDetailUI.R6(zBooleanValue, 2097152L, 50);
                        }
                        i16 = i17;
                    }
                }
            } else if (kotlin.jvm.internal.o.b(str, "settings_shopping_switch")) {
                settingManageFindMoreDetailUI.R6(zBooleanValue, 4194304L, 51);
                i16 = 6;
            } else {
                if (kotlin.jvm.internal.o.b(str, "settings_game_switch")) {
                    i17 = 7;
                    boolean z19 = settingManageFindMoreDetailUI.f150844r;
                    if (z19 && settingManageFindMoreDetailUI.f150847u && zBooleanValue) {
                        yp3.k0.i(settingManageFindMoreDetailUI, 8388608L, new z4(settingManageFindMoreDetailUI, zBooleanValue), new a5(zBooleanValue, settingManageFindMoreDetailUI), 2);
                        z17 = z16;
                    } else if (z19 && settingManageFindMoreDetailUI.f150847u && !zBooleanValue) {
                        String string3 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.lxr);
                        kotlin.jvm.internal.o.f(string3, "getString(...)");
                        String string4 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.lxq);
                        kotlin.jvm.internal.o.f(string4, "getString(...)");
                        String string5 = settingManageFindMoreDetailUI.getString(R.string.so);
                        kotlin.jvm.internal.o.d(string5);
                        settingManageFindMoreDetailUI.O6(zBooleanValue, 7, string3, string4, null, string5);
                        z16 = true;
                        z17 = z16;
                    } else {
                        settingManageFindMoreDetailUI.R6(zBooleanValue, 8388608L, 52);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, zBooleanValue ? 0L : 1L, 1L, false);
                        i16 = 7;
                    }
                } else if (kotlin.jvm.internal.o.b(str, "settings_miniprogram_switch")) {
                    boolean z26 = settingManageFindMoreDetailUI.f150844r;
                    if (z26 && settingManageFindMoreDetailUI.f150847u && zBooleanValue) {
                        yp3.k0.i(settingManageFindMoreDetailUI, 16777216L, new b5(settingManageFindMoreDetailUI, zBooleanValue), new c5(zBooleanValue, settingManageFindMoreDetailUI), 2);
                        i16 = -1;
                    } else if (z26 && settingManageFindMoreDetailUI.f150847u && !zBooleanValue) {
                        i17 = 8;
                        String string6 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.iju);
                        kotlin.jvm.internal.o.f(string6, "getString(...)");
                        String string7 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ijt);
                        kotlin.jvm.internal.o.f(string7, "getString(...)");
                        settingManageFindMoreDetailUI.O6(zBooleanValue, 8, string6, string7, new d5(settingManageFindMoreDetailUI, zBooleanValue), "");
                        z16 = true;
                        z17 = z16;
                    } else {
                        settingManageFindMoreDetailUI.R6(zBooleanValue, 16777216L, 53);
                        if (!zBooleanValue) {
                            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).da();
                        }
                        i16 = 8;
                    }
                } else if (kotlin.jvm.internal.o.b(str, "settings_wechatout_switch")) {
                    settingManageFindMoreDetailUI.R6(zBooleanValue, 33554432L, 54);
                    i16 = 9;
                } else if (kotlin.jvm.internal.o.b(str, "settings_shake_switch")) {
                    settingManageFindMoreDetailUI.S6(zBooleanValue, 256);
                    i16 = 2;
                } else if (kotlin.jvm.internal.o.b(str, "settings_nearby_switch")) {
                    settingManageFindMoreDetailUI.S6(zBooleanValue, 512);
                    i16 = 4;
                } else if (kotlin.jvm.internal.o.b(str, "settings_nearby_live_friend_switch")) {
                    settingManageFindMoreDetailUI.R6(zBooleanValue, 70368744177664L, 61);
                    j16 = zBooleanValue ? 1L : 0L;
                    DiscoverViewEntranceSettingStruct discoverViewEntranceSettingStruct = new DiscoverViewEntranceSettingStruct();
                    discoverViewEntranceSettingStruct.f53106d = 12L;
                    discoverViewEntranceSettingStruct.f53107e = j16;
                    discoverViewEntranceSettingStruct.f53108f = 1L;
                    discoverViewEntranceSettingStruct.k();
                    com.tencent.mm.sdk.platformtools.m2.j("FindMoreSettingReport", "reportSwitch " + discoverViewEntranceSettingStruct.n(), null);
                    i16 = 12;
                } else if (kotlin.jvm.internal.o.b(str, "settings_look_switch")) {
                    boolean z27 = settingManageFindMoreDetailUI.f150844r;
                    i17 = 10;
                    if (z27 && settingManageFindMoreDetailUI.f150847u && zBooleanValue) {
                        yp3.k0.i(settingManageFindMoreDetailUI, 67108864L, new e5(settingManageFindMoreDetailUI, zBooleanValue), new f5(zBooleanValue, settingManageFindMoreDetailUI), 2);
                    } else if (settingManageFindMoreDetailUI.f150845s || !z27 || !settingManageFindMoreDetailUI.f150847u || zBooleanValue) {
                        settingManageFindMoreDetailUI.P6(zBooleanValue);
                    } else {
                        String string8 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ik0);
                        kotlin.jvm.internal.o.f(string8, "getString(...)");
                        String string9 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ijz);
                        kotlin.jvm.internal.o.f(string9, "getString(...)");
                        settingManageFindMoreDetailUI.O6(zBooleanValue, 10, string8, string9, null, "");
                        z16 = true;
                        z17 = z16;
                    }
                    i16 = i17;
                } else if (kotlin.jvm.internal.o.b(str, "settings_finder_switch")) {
                    boolean z28 = settingManageFindMoreDetailUI.f150844r;
                    i17 = 11;
                    if (z28 && settingManageFindMoreDetailUI.f150847u && zBooleanValue) {
                        yp3.k0.i(settingManageFindMoreDetailUI, 34359738368L, new v4(settingManageFindMoreDetailUI, zBooleanValue), new w4(zBooleanValue, settingManageFindMoreDetailUI), 2);
                    } else if (z28 && settingManageFindMoreDetailUI.f150847u && !zBooleanValue) {
                        String string10 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ijw);
                        kotlin.jvm.internal.o.f(string10, "getString(...)");
                        String string11 = settingManageFindMoreDetailUI.getContext().getResources().getString(R.string.ijv);
                        kotlin.jvm.internal.o.f(string11, "getString(...)");
                        settingManageFindMoreDetailUI.O6(zBooleanValue, 11, string10, string11, null, "");
                        z16 = true;
                        z17 = z16;
                    } else {
                        settingManageFindMoreDetailUI.R6(zBooleanValue, 34359738368L, 57);
                    }
                    i16 = i17;
                } else {
                    if (kotlin.jvm.internal.o.b(str, ((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).aa())) {
                        if (com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryFinderLive.k(settingManageFindMoreDetailUI, null)) {
                            settingManageFindMoreDetailUI.R6(zBooleanValue, 9007199254740992L, 65);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch finderlive 65", null);
                            j16 = zBooleanValue ? 1L : 0L;
                            DiscoverViewEntranceSettingStruct discoverViewEntranceSettingStruct2 = new DiscoverViewEntranceSettingStruct();
                            discoverViewEntranceSettingStruct2.f53106d = 13L;
                            discoverViewEntranceSettingStruct2.f53107e = j16;
                            discoverViewEntranceSettingStruct2.f53108f = 1L;
                            discoverViewEntranceSettingStruct2.k();
                            com.tencent.mm.sdk.platformtools.m2.j("FindMoreSettingReport", "reportSwitch " + discoverViewEntranceSettingStruct2.n(), null);
                            i16 = 13;
                        }
                        SettingManageFindMoreDetailUI.L6(settingManageFindMoreDetailUI, zBooleanValue);
                        mp3.b.f306139a.c(zBooleanValue, settingManageFindMoreDetailUI.f150848v, 1L);
                        return oh5.f0.f319900a;
                    }
                    if (kotlin.jvm.internal.o.b(str, "settings_ting_switch")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch ting isShow: %s", Boolean.valueOf(zBooleanValue));
                        settingManageFindMoreDetailUI.Q6(zBooleanValue, 32768L);
                        i16 = 14;
                    } else {
                        i16 = -1;
                    }
                }
                i16 = i17;
                z16 = z17;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingManageFindMoreDetailUI", "needShowCloseSwitchDilaogTips = %s", Boolean.valueOf(z16));
        if (!z16 && i16 >= 0) {
            settingManageFindMoreDetailUI.f150842p.put(Integer.valueOf(i16), Integer.valueOf(zBooleanValue ? 1 : 0));
        }
        SettingManageFindMoreDetailUI.L6(settingManageFindMoreDetailUI, zBooleanValue);
        mp3.b.f306139a.c(zBooleanValue, settingManageFindMoreDetailUI.f150848v, 1L);
        return oh5.f0.f319900a;
    }
}
