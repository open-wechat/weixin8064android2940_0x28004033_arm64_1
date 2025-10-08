package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes2.dex */
public final class n3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ug2.g0 f114906d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f114907e;

    /* renamed from: f */
    public final /* synthetic */ t3 f114908f;

    public n3(ug2.g0 g0Var, c75.s0 s0Var, t3 t3Var) {
        this.f114906d = g0Var;
        this.f114907e = s0Var;
        this.f114908f = t3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/PlayTogetherLivingConvert$bindAvatarLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        c75.s0 s0Var = this.f114907e;
        long adapterPosition = s0Var.getAdapterPosition();
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        String strValueOf = String.valueOf(jzVar != null ? jzVar.f126830m : 0);
        ug2.g0 g0Var = this.f114906d;
        ((yc2.h0) qaVar).sb(g0Var, adapterPosition, strValueOf);
        this.f114908f.f115006g.invoke(g0Var.getFeedObject(), g0Var.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/PlayTogetherLivingConvert$bindAvatarLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
