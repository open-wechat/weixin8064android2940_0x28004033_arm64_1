package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.SummaryTextPreference;
import wq4.oi3;

/* loaded from: classes9.dex */
public class bk implements af4.o {

    /* renamed from: a */
    public final /* synthetic */ SummaryTextPreference f151427a;

    /* renamed from: b */
    public final /* synthetic */ String f151428b;

    /* renamed from: c */
    public final /* synthetic */ SettingsPersonalInfoUI f151429c;

    public bk(SettingsPersonalInfoUI settingsPersonalInfoUI, SummaryTextPreference summaryTextPreference, String str) {
        this.f151429c = settingsPersonalInfoUI;
        this.f151427a = summaryTextPreference;
        this.f151428b = str;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        String string;
        oi3 oi3Var = (oi3) obj;
        boolean z16 = oi3Var.f406583e;
        SettingsPersonalInfoUI settingsPersonalInfoUI = this.f151429c;
        if (z16) {
            string = settingsPersonalInfoUI.getString(R.string.isy);
        } else if (oi3Var.f406582d > 0) {
            string = oi3Var.f406582d + " " + settingsPersonalInfoUI.getString(R.string.j1_);
        } else {
            string = "";
        }
        this.f151427a.P(string);
        if (string.equals(this.f151428b)) {
            return;
        }
        com.tencent.mm.ui.base.preference.r rVar = settingsPersonalInfoUI.f151195f;
        if (rVar instanceof com.tencent.mm.ui.base.preference.h0) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
