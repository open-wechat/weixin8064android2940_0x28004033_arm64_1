package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136243d;

    public w0(w1 w1Var) {
        this.f136243d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f136243d;
        if (w1Var.f136259t.getCount() == 0) {
            w1Var.t();
        } else {
            w1Var.y(v1.COLLAPSED);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
