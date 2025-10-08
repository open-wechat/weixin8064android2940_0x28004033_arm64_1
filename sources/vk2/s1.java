package vk2;

import android.view.View;
import java.util.ArrayList;
import wq4.in2;

/* loaded from: classes3.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u1 f383893d;

    /* renamed from: e */
    public final /* synthetic */ in2 f383894e;

    public s1(u1 u1Var, in2 in2Var) {
        this.f383893d = u1Var;
        this.f383894e = in2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderProductLabelAdapter$ProductLabelViewHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u1 u1Var = this.f383893d;
        u1Var.getClass();
        in2 labelItem = this.f383894e;
        kotlin.jvm.internal.o.g(labelItem, "labelItem");
        u1Var.f383908e.f383912d.a(labelItem, u1Var.getPosition(), true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderProductLabelAdapter$ProductLabelViewHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
