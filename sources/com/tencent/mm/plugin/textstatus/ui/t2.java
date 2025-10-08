package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f164340d;

    public t2(e3 e3Var) {
        this.f164340d = e3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/StatusCardView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s44.m0 m0Var = this.f164340d.f163944u1;
        if (m0Var != null) {
            m0Var.a(1, view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/StatusCardView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
