package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f89619d;

    public e3(g3 g3Var) {
        this.f89619d = g3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardMsgEntranceController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g3 g3Var = this.f89619d;
        um1.d.b(g3Var.f89634e, false);
        gm1.t0.ya().d();
        g3Var.a();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardMsgCenterView", 0, "", "", 1, 0, "", 0, "");
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
