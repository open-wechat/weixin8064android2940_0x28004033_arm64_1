package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class wr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f161475d;

    public wr(SnsTimeLineUI snsTimeLineUI) {
        this.f161475d = snsTimeLineUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$58");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$58", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsTimeLineUI.O6(this.f161475d).h();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.F().f58363q = 2L;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$58", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$58");
    }
}
