package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f163973d;

    public f0(m0 m0Var) {
        this.f163973d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s44.m0 m0Var = this.f163973d.K;
        if (m0Var != null) {
            m0Var.a(1, view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
