package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i9 f158615d;

    public g9(i9 i9Var) {
        this.f158615d = i9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightWidget$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i9 i9Var = this.f158615d;
        if (!com.tencent.mm.vfs.w6.k(i9.o(i9Var))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "click videopath is not exist " + i9.o(i9Var), null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SightWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightWidget$2");
            return;
        }
        if (i9.p(i9Var) != null) {
            i9.p(i9Var).dismiss();
            SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SightWidget");
            i9Var.f158808p = null;
            SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SightWidget");
        }
        oq3.n nVar = new oq3.n(i9Var.f159994d);
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SightWidget");
        i9Var.f158808p = nVar;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SightWidget");
        oq3.n nVarP = i9.p(i9Var);
        String strO = i9.o(i9Var);
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SightWidget");
        String str = i9Var.f158801i;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SightWidget");
        nVarP.f321433f = strO;
        nVarP.f321434g = str;
        oq3.n nVarP2 = i9.p(i9Var);
        nVarP2.f321435h = 0;
        nVarP2.f321436i = 0;
        nVarP2.f321437m = 1;
        i9.p(i9Var).show();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SightWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightWidget$2");
    }
}
