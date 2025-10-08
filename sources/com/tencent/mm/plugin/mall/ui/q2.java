package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class q2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f139694d;

    public q2(r2 r2Var) {
        this.f139694d = r2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/MallWalletUI$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f139694d.f139700e.f139709a.f139545m.dismiss();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 5);
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/MallWalletUI$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
