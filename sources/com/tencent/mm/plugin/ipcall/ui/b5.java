package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class b5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponUI f134287d;

    public b5(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134287d = iPCallShareCouponUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallShareCouponUI.L6(this.f134287d);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
