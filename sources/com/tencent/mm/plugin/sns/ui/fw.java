package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class fw implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUI f158594d;

    public fw(SnsWsFoldDetailUI snsWsFoldDetailUI) {
        this.f158594d = snsWsFoldDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "click unfold button", null);
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("clickUnfoldButton", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var.f155114a0.f57815l = 1L;
        SnsMethodCalculate.markEndTimeMs("clickUnfoldButton", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        int i16 = SnsWsFoldDetailUI.E;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        SnsWsFoldDetailUI snsWsFoldDetailUI = this.f158594d;
        snsWsFoldDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showUnfoldListBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        String string = snsWsFoldDetailUI.getString(R.string.ji8);
        com.tencent.mm.storage.d3 d3Var = snsWsFoldDetailUI.f157909s;
        if (d3Var != null) {
            int i17 = d3Var.I;
            if (i17 == 1) {
                string = snsWsFoldDetailUI.getString(R.string.ji7);
            } else if (i17 == 2) {
                string = snsWsFoldDetailUI.getString(R.string.ji6);
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) snsWsFoldDetailUI, 1, true);
        i1Var.q(string, 17, is4.a.b(snsWsFoldDetailUI.getContext(), 14));
        i1Var.f198461i = new hw(snsWsFoldDetailUI);
        i1Var.f198469q = new iw(snsWsFoldDetailUI);
        i1Var.u();
        SnsMethodCalculate.markEndTimeMs("showUnfoldListBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$5");
    }
}
