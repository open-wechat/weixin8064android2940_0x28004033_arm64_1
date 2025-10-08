package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h2 f163920d;

    public e2(h2 h2Var) {
        this.f163920d = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/ProfileCardView$fixLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f163920d.k();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/ProfileCardView$fixLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
