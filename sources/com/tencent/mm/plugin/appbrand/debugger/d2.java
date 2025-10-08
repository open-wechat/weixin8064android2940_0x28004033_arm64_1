package com.tencent.mm.plugin.appbrand.debugger;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l2 f73308d;

    public d2(l2 l2Var) {
        this.f73308d = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/debugger/RemoteDebugView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f73308d.onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/debugger/RemoteDebugView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
