package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class pi implements ExpandableListView.OnGroupClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsLabelUI f160195a;

    public pi(SnsLabelUI snsLabelUI) {
        this.f160195a = snsLabelUI;
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView expandableListView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2");
        boolean zA = com.tencent.mm.plugin.sns.model.j4.a();
        SnsLabelUI snsLabelUI = this.f160195a;
        if (zA && snsLabelUI.getIntent().getBooleanExtra("Kis_with_together", false) && i16 == 1) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(snsLabelUI);
            r1Var.g(snsLabelUI.getString(R.string.jhr));
            r1Var.m(R.string.f46425vi);
            r1Var.o();
            SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2");
            return false;
        }
        int i17 = SnsLabelUI.K6(snsLabelUI).f332100h;
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.b0(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "user click [previousGroup: %d    onGroupClick:%d]", Integer.valueOf(i17), Integer.valueOf(i16));
        if (i16 <= 1) {
            if (i17 > 1) {
                SnsLabelUI.R6(snsLabelUI).c(i17);
            }
            SnsLabelUI.K6(snsLabelUI).f332100h = i16;
            SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2");
            return false;
        }
        if (SnsLabelUI.O6(snsLabelUI) != null && SnsLabelUI.O6(snsLabelUI).size() != 0) {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            int iU6 = snsLabelUI.U6();
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            if (iU6 == 0) {
                SnsLabelUI.Q6(snsLabelUI, i16);
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                SnsMethodCalculate.markStartTimeMs("showTransformDialog", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                tw4.e1.x(snsLabelUI, snsLabelUI.getString(R.string.f48989jc5), null, snsLabelUI.getString(R.string.f48988jc4), new ti(snsLabelUI));
                SnsMethodCalculate.markEndTimeMs("showTransformDialog", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "dz[previousGroup: need transform]", null);
                SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2");
                return true;
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        boolean z16 = snsLabelUI.f157458s;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            snsLabelUI.f157456q = true;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            SnsLabelUI.Q6(snsLabelUI, i16);
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(snsLabelUI, null, snsLabelUI.getString(R.string.jbl), false, false, null);
            SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            snsLabelUI.f157460u = r3VarP;
            SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "dz[previousGroup: isGettingTagInfo]", null);
            SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2");
            return true;
        }
        if (i17 != i16) {
            if (i17 == 2) {
                SnsLabelUI.R6(snsLabelUI).collapseGroup(2);
                SnsLabelUI.K6(snsLabelUI).f332103k.clear();
                SnsLabelUI.K6(snsLabelUI).f332105m.clear();
            } else if (i17 == 3) {
                SnsLabelUI.R6(snsLabelUI).collapseGroup(3);
                SnsLabelUI.K6(snsLabelUI).f332104l.clear();
                SnsLabelUI.K6(snsLabelUI).f332106n.clear();
            }
            SnsLabelUI.R6(snsLabelUI).post(new oi(this, i16));
        } else if (SnsLabelUI.R6(snsLabelUI).isGroupExpanded(i16)) {
            SnsLabelUI.R6(snsLabelUI).c(i16);
        } else {
            SnsLabelUI.R6(snsLabelUI).d(i16);
        }
        SnsLabelUI.K6(snsLabelUI).f332100h = i16;
        SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2");
        return true;
    }
}
