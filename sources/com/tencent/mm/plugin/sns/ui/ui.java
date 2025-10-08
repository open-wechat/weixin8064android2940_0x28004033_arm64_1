package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ui implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f160700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsLabelUI f160701e;

    public ui(SnsLabelUI snsLabelUI, String str) {
        this.f160701e = snsLabelUI;
        this.f160700d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIndexOf;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$7");
        ArrayList arrayList = (ArrayList) ((kz2.b) lz2.a.a()).d();
        SnsLabelUI snsLabelUI = this.f160701e;
        SnsLabelUI.N6(snsLabelUI, arrayList);
        if (SnsLabelUI.M6(snsLabelUI) == null) {
            SnsLabelUI.N6(snsLabelUI, new ArrayList());
        }
        String str = this.f160700d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            iIndexOf = -1;
        } else {
            if (!SnsLabelUI.M6(snsLabelUI).contains(str)) {
                SnsLabelUI.M6(snsLabelUI).add(str);
            }
            iIndexOf = SnsLabelUI.M6(snsLabelUI).indexOf(str);
        }
        SnsLabelUI.K6(snsLabelUI).h(SnsLabelUI.M6(snsLabelUI));
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.S6();
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsLabelUI.K6(snsLabelUI).f332100h = SnsLabelUI.P6(snsLabelUI);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && iIndexOf != -1) {
            if (SnsLabelUI.P6(snsLabelUI) == 2) {
                SnsLabelUI.K6(snsLabelUI).f332103k.add(str);
                q04.a aVarK6 = SnsLabelUI.K6(snsLabelUI);
                SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                ArrayList arrayList2 = snsLabelUI.f157462w;
                SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                aVarK6.f332109q = new ArrayList(arrayList2);
                SnsLabelUI.K6(snsLabelUI).f332105m.clear();
            } else if (SnsLabelUI.P6(snsLabelUI) == 3) {
                SnsLabelUI.K6(snsLabelUI).f332104l.add(str);
                q04.a aVarK62 = SnsLabelUI.K6(snsLabelUI);
                SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                ArrayList arrayList3 = snsLabelUI.f157462w;
                SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                aVarK62.f332110r = new ArrayList(arrayList3);
                SnsLabelUI.K6(snsLabelUI).f332106n.clear();
            }
        }
        SnsLabelUI.K6(snsLabelUI).notifyDataSetChanged();
        SnsLabelUI.R6(snsLabelUI).expandGroup(SnsLabelUI.P6(snsLabelUI));
        SnsMethodCalculate.markStartTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.f157461v = null;
        SnsMethodCalculate.markEndTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$7");
    }
}
