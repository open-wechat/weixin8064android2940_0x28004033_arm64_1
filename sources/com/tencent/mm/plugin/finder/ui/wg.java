package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class wg implements com.tencent.mm.ui.tools.j7 {

    /* renamed from: d, reason: collision with root package name */
    public SettingFragment f122222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSettingsUI f122223e;

    public wg(FinderSettingsUI finderSettingsUI) {
        this.f122223e = finderSettingsUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        FinderSettingsUI finderSettingsUI = this.f122223e;
        this.f122222d = (SettingFragment) finderSettingsUI.g.get(finderSettingsUI.f);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String searchText) {
        kotlin.jvm.internal.o.g(searchText, "searchText");
        SettingFragment settingFragment = this.f122222d;
        if (settingFragment == null) {
            return;
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(settingFragment).a(ViewBindUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ViewBindUIC viewBindUIC = (ViewBindUIC) c1VarA;
        ArrayList arrayList = settingFragment.f121166t;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (wk5.n0.y(((o32.g) obj).f316324d, searchText, true)) {
                arrayList2.add(obj);
            }
        }
        viewBindUIC.B3(arrayList2);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        SettingFragment settingFragment = this.f122222d;
        if (settingFragment == null) {
            return;
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(settingFragment).a(ViewBindUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((ViewBindUIC) c1VarA).B3(settingFragment.f121166t);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
