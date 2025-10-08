package com.tencent.mm.plugin.product.ui;

import android.view.View;
import com.tencent.mm.modelbase.s1;
import java.util.ArrayList;
import wq4.ku5;

/* loaded from: classes13.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductSubmitUI f144465d;

    public a1(MallProductSubmitUI mallProductSubmitUI) {
        this.f144465d = mallProductSubmitUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSubmitUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nf3.j jVar = this.f144465d.f144442z.f144563g;
        if (jVar.b()) {
            if (jVar.o() == 0) {
                rg0.j1.i();
                s1 s1Var = rg0.j1.n().f345592b;
                ku5 ku5VarN = jVar.n();
                of3.n nVar = jVar.f310899b.f310950f;
                s1Var.g(new nf3.r(ku5VarN, nVar != null ? nVar.f319359d : null));
            } else {
                rg0.j1.i();
                s1 s1Var2 = rg0.j1.n().f345592b;
                ku5 ku5VarN2 = jVar.n();
                of3.n nVar2 = jVar.f310899b.f310950f;
                s1Var2.g(new nf3.s(ku5VarN2, nVar2 != null ? nVar2.f319359d : null));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSubmitUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
