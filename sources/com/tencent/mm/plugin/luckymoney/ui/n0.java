package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f138591d;

    public n0(p0 p0Var) {
        this.f138591d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 12, 0, 0, 0, 2);
        com.tencent.mm.plugin.luckymoney.model.z4.p(this.f138591d.f138654e, 1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
