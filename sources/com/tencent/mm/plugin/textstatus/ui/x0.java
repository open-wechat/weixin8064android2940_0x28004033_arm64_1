package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f164429d;

    public x0(e1 e1Var) {
        this.f164429d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$handleNotifyV3WithStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r44.f0.f341985a.t();
        f64.o oVar = f64.o.f226133a;
        e1 e1Var = this.f164429d;
        Context context = e1Var.f163895i;
        String strM = e1Var.m();
        b64.f fVar = e1Var.f163919z;
        Object obj = e1Var.T;
        f64.o.g(oVar, context, 28L, strM, fVar, 0L, 0L, 0L, ((r54.e1) obj).u(6), null, null, 0L, 1904, null);
        ((r54.a0) obj).a0(e1Var.f163895i);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$handleNotifyV3WithStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
