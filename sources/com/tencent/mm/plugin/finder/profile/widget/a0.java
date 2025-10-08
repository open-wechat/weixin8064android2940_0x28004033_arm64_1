package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.mo4;

/* loaded from: classes2.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f117607d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f117608e;

    /* renamed from: f */
    public final /* synthetic */ String f117609f;

    public a0(d0 d0Var, kotlin.jvm.internal.h0 h0Var, String str) {
        this.f117607d = d0Var;
        this.f117608e = h0Var;
        this.f117609f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderEnterpriseAddWidget$handleEnterprise$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f117607d;
        if (!d0Var.f117671h) {
            d0Var.f117671h = true;
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
            kotlin.jvm.internal.h0 h0Var = this.f117608e;
            String str = (String) h0Var.f292782d;
            mo4 mo4Var = new mo4();
            String str2 = this.f117609f;
            mo4Var.f405054e = str2;
            mo4Var.f405053d = 1;
            ((n60.k) b0Var).getClass();
            s1VarD.g(new ox0.e0(str, true, mo4Var));
            d0Var.f117667d = com.tencent.mm.ui.widget.dialog.r3.g(d0Var.b().getContext(), d0Var.b().getContext().getString(R.string.ggd), true, 3, null);
            d0.a(d0Var, 1, str2, (String) h0Var.f292782d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderEnterpriseAddWidget$handleEnterprise$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
