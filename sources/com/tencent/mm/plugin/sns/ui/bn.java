package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class bn implements tw4.d1 {

    /* renamed from: a */
    public final /* synthetic */ cn f158234a;

    public bn(cn cnVar) {
        this.f158234a = cnVar;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        cn cnVar = this.f158234a;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem$1");
        try {
            Object obj = cnVar.f158320d;
            boolean z16 = obj instanceof int[];
            com.tencent.mm.storage.y2 y2Var = cnVar.f158319c;
            if (z16) {
                int i18 = ((int[]) obj)[i16];
                if (rg0.j1.a()) {
                    rg0.j1.u().d().x(y2Var, Integer.valueOf(i18));
                }
            } else if (obj instanceof long[]) {
                long j16 = ((long[]) obj)[i16];
                if (rg0.j1.a()) {
                    rg0.j1.u().d().x(y2Var, Long.valueOf(j16));
                }
            }
            SnsSettingUI snsSettingUI = cnVar.f158321e;
            int i19 = SnsSettingUI.h;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
            an anVar = snsSettingUI.g;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
            anVar.notifyDataSetChanged();
        } catch (Exception e16) {
            SnsSettingUI snsSettingUI2 = cnVar.f158321e;
            int i26 = SnsSettingUI.h;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
            String str = snsSettingUI2.e;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem$1");
    }
}
