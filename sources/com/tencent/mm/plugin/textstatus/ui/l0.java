package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b64.f f164127d;

    /* renamed from: e */
    public final /* synthetic */ m0 f164128e;

    public l0(b64.f fVar, m0 m0Var) {
        this.f164127d = fVar;
        this.f164128e = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView$update$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b64.f fVar = this.f164127d;
        e64.o0 o0VarX = fVar != null ? ja0.i0.x(fVar, false, 1, null) : null;
        if (o0VarX != null) {
            m0 m0Var = this.f164128e;
            Context context = m0Var.f164149g;
            n54.a.d(o0VarX);
            s44.o0 o0VarK = ((r54.k) m0Var.f164157r).k();
            LinkedList jumpInfos = o0VarX.f219266g;
            kotlin.jvm.internal.o.f(jumpInfos, "jumpInfos");
            kotlin.jvm.internal.o.g(context, "context");
            if (o0VarK != null) {
                o0VarK.c(context);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView$update$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
