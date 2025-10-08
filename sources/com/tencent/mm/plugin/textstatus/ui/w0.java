package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f164410d;

    public w0(e1 e1Var) {
        this.f164410d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$handleNotifyNoStatusV3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r44.f0.f341985a.t();
        e1 e1Var = this.f164410d;
        ((r54.a0) e1Var.T).a0(e1Var.f163895i);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$handleNotifyNoStatusV3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
