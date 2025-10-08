package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class af implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfQRCodeUI f121200d;

    /* renamed from: e */
    public final /* synthetic */ b32.s1 f121201e;

    public af(FinderSelfQRCodeUI finderSelfQRCodeUI, b32.s1 s1Var) {
        this.f121200d = finderSelfQRCodeUI;
        this.f121201e = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String strO0 = this.f121201e.O0();
        int i16 = FinderSelfQRCodeUI.B;
        this.f121200d.T6(strO0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
