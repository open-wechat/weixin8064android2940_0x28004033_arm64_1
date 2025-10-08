package com.tencent.mm.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DoubleTabView f196376d;

    public q3(DoubleTabView doubleTabView) {
        this.f196376d = doubleTabView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/DoubleTabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        r3 r3Var = this.f196376d.f185046q;
        if (r3Var != null) {
            ((n) r3Var).f196225a.mViewPager.setCurrentItem(iIntValue, true);
        }
        ie0.a.h(this, "com/tencent/mm/ui/DoubleTabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
