package com.tencent.mm.plugin.address.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.ui.base.CustomViewPager;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f70279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70280e;

    public z0(m1 m1Var, int i16) {
        this.f70279d = m1Var;
        this.f70280e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/SelectAddressDialog$initContentView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CustomViewPager customViewPagerC = this.f70279d.C();
        if (customViewPagerC != null) {
            customViewPagerC.setCurrentItem(this.f70280e, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/SelectAddressDialog$initContentView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
