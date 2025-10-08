package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.plugin.address.model.RcptItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f70161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RcptItem f70162e;

    public d1(m1 m1Var, RcptItem rcptItem) {
        this.f70161d = m1Var;
        this.f70162e = rcptItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/SelectAddressDialog$initContentView$5$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f70161d.f70209r;
        RcptItem item = this.f70162e;
        kotlin.jvm.internal.o.f(item, "$item");
        lVar.invoke(item);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/SelectAddressDialog$initContentView$5$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
