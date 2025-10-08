package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f98623d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98624e;

    public q6(sf2.y0 y0Var, c75.s0 s0Var) {
        this.f98623d = y0Var;
        this.f98624e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jz jzVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        sf2.y0 y0Var = this.f98623d;
        String strE1 = y0Var.f355659d.e1();
        c75.s0 s0Var = this.f98624e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ye(strE1, context);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (context2 instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ya(1, y0Var.f355659d.field_feedId, jzVar.J3(), 2, y0Var.f355659d.e1());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
