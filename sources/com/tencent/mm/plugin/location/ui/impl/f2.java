package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f136141d;

    public f2(x1 x1Var) {
        this.f136141d = x1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/TrackMapUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x1 x1Var = this.f136141d;
        x1Var.j();
        x1Var.p();
        x1Var.f136058d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
