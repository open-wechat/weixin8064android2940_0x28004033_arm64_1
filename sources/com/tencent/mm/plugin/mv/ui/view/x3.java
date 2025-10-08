package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.uic.q7;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f143168d;

    public x3(z3 z3Var) {
        this.f143168d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvTipsPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z3 z3Var = this.f143168d;
        y3 y3Var = z3Var.f143180d;
        if (y3Var != null) {
            z3Var.getClass();
            AppCompatActivity activity = ((com.tencent.mm.plugin.mv.ui.uic.d1) y3Var).f142279a;
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(q7.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((q7) c1VarA).D3(null, true, 2);
        }
        z3Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvTipsPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
