package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class yu implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsUserUI f161755d;

    public yu(SnsUserUI snsUserUI) {
        this.f161755d = snsUserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$13");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUserUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsUserUI.U;
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsUserUI snsUserUI = this.f161755d;
        snsUserUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showSnsDatePicker", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "showSnsDatePicker: ", null);
        pw3.p0 p0Var = snsUserUI.I;
        if (p0Var == null || com.tencent.mm.sdk.platformtools.x8.L0(p0Var.f331541a) || com.tencent.mm.sdk.platformtools.x8.L0(snsUserUI.I.f331542b)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsUserUI", "mDateInfo == null or displayYears == null or displayMonths == null, don't do anything", null);
        } else {
            snsUserUI.f157872g.r();
            pw3.p0 p0Var2 = snsUserUI.I;
            com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(snsUserUI, p0Var2.f331541a, p0Var2.f331542b);
            b0Var.g(View.inflate(snsUserUI.getContext(), R.layout.cv2, null));
            int iIndexOf = snsUserUI.I.f331541a.indexOf(String.valueOf(snsUserUI.D));
            int iIndexOf2 = (iIndexOf < 0 || iIndexOf >= snsUserUI.I.f331542b.size() || snsUserUI.I.f331542b.get(iIndexOf) == null) ? -1 : ((List) snsUserUI.I.f331542b.get(iIndexOf)).indexOf(String.valueOf(snsUserUI.E));
            if (iIndexOf != -1 && iIndexOf2 != -1) {
                b0Var.j(iIndexOf, iIndexOf2);
            } else if (iIndexOf != -1) {
                b0Var.i(iIndexOf);
            } else if (iIndexOf2 != -1) {
                b0Var.j(0, iIndexOf2);
            }
            b0Var.f198850t = new zu(snsUserUI, b0Var);
            b0Var.l();
        }
        SnsMethodCalculate.markEndTimeMs("showSnsDatePicker", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (SnsUserUI.T6(snsUserUI) != null) {
            SnsUIAction snsUIActionT6 = SnsUserUI.T6(snsUserUI);
            snsUIActionT6.getClass();
            SnsMethodCalculate.markStartTimeMs("onIsLoading", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            LoadingMoreView loadingMoreView = snsUIActionT6.f157765o;
            loadingMoreView.getClass();
            SnsMethodCalculate.markStartTimeMs("onLoading", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
            loadingMoreView.f156593f.setVisibility(0);
            loadingMoreView.f156594g.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("onLoading", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
            SnsMethodCalculate.markEndTimeMs("onIsLoading", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsUserUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$13");
    }
}
