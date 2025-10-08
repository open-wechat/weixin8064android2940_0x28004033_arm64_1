package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f164283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f164284e;

    public r0(e1 e1Var, Context context) {
        this.f164283d = e1Var;
        this.f164284e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f164283d;
        ((r54.a0) e1Var.T).a0(this.f164284e);
        f64.o oVar = f64.o.f226133a;
        int i16 = 1;
        String strValueOf = String.valueOf(j54.a.b(r44.f0.f341985a.H(), null, 1, null));
        int i17 = e1Var.f163906r1.f351854a;
        if (i17 == 1) {
            i16 = 2;
        } else if (i17 == 2) {
            i16 = 3;
        }
        f64.o.f(oVar, 21L, strValueOf, null, i16, null, 0L, 52, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
