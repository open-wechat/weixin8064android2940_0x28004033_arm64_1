package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class li implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsLabelUI f159738d;

    public li(SnsLabelUI snsLabelUI) {
        this.f159738d = snsLabelUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$11");
        SnsLabelUI snsLabelUI = this.f159738d;
        SnsLabelUI.K6(snsLabelUI).f332100h = SnsLabelUI.P6(snsLabelUI);
        if (SnsLabelUI.O6(snsLabelUI) != null) {
            if (SnsLabelUI.M6(snsLabelUI) == null) {
                SnsLabelUI.N6(snsLabelUI, SnsLabelUI.O6(snsLabelUI));
            } else {
                SnsLabelUI.M6(snsLabelUI).addAll(SnsLabelUI.O6(snsLabelUI));
            }
            Iterator it = SnsLabelUI.O6(snsLabelUI).iterator();
            while (it.hasNext()) {
                SnsLabelUI.K6(snsLabelUI).d((String) it.next());
            }
            HashSet hashSet = new HashSet(SnsLabelUI.M6(snsLabelUI));
            SnsLabelUI.M6(snsLabelUI).clear();
            SnsLabelUI.M6(snsLabelUI).addAll(hashSet);
            SnsLabelUI.O6(snsLabelUI).clear();
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            snsLabelUI.A = null;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            hashSet.clear();
        }
        SnsLabelUI.K6(snsLabelUI).h(SnsLabelUI.M6(snsLabelUI));
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        snsLabelUI.S6();
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        SnsLabelUI.K6(snsLabelUI).notifyDataSetChanged();
        SnsLabelUI.R6(snsLabelUI).d(SnsLabelUI.K6(snsLabelUI).f332100h);
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        com.tencent.mm.ui.widget.dialog.r3 r3Var = snsLabelUI.f157460u;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        if (r3Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = snsLabelUI.f157460u;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            if (r3Var2.isShowing()) {
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                com.tencent.mm.ui.widget.dialog.r3 r3Var3 = snsLabelUI.f157460u;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                r3Var3.dismiss();
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$11");
    }
}
