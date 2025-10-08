package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88777d;

    public m(BizTestUI bizTestUI) {
        this.f88777d = bizTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.wechat.aff.brand_service.u uVarB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$onCreate$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).getClass();
        cv.n2 n2Var = cv.n2.f206282a;
        if (cv.n2.f206288g && (uVarB = n2Var.b()) != null) {
            uVarB.s();
        }
        BizTestUI.K6(this.f88777d);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$onCreate$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
