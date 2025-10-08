package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.View;
import f74.k8;
import java.util.ArrayList;
import vj.i9;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88737d;

    public k(BizTestUI bizTestUI) {
        this.f88737d = bizTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BizTestUI.i;
        this.f88737d.getClass();
        ((k8) ((i9) bv4.n0.c(i9.class))).getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTestUI$onCreate$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
