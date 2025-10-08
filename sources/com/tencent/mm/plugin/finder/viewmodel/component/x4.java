package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c5 f128251d;

    public x4(c5 c5Var) {
        this.f128251d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderAtManagerHeaderUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f128251d.f125945m;
        if (eVar == null) {
            kotlin.jvm.internal.o.o("stateMachine");
            throw null;
        }
        eVar.d(false);
        eVar.c(d.f126049h);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAtManagerHeaderUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
