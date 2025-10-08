package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class w4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c5 f128154d;

    public w4(c5 c5Var) {
        this.f128154d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderAtManagerHeaderUIC$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c5 c5Var = this.f128154d;
        if (!c5Var.getActivity().isFinishing()) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            AppCompatActivity activity = c5Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            f3Var.df(1, "manage_return", "", ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
            e eVar = c5Var.f125945m;
            if (eVar == null) {
                kotlin.jvm.internal.o.o("stateMachine");
                throw null;
            }
            eVar.c(d.f126050i);
            c5Var.getActivity().finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAtManagerHeaderUIC$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
