package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class o6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f98463d;

    /* renamed from: e */
    public final /* synthetic */ String f98464e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f98465f;

    /* renamed from: g */
    public final /* synthetic */ a7 f98466g;

    public o6(c75.s0 s0Var, String str, sf2.y0 y0Var, a7 a7Var) {
        this.f98463d = s0Var;
        this.f98464e = str;
        this.f98465f = y0Var;
        this.f98466g = a7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        c75.s0 s0Var = this.f98463d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str = this.f98464e;
        sf2.y0 y0Var = this.f98465f;
        a7 a7Var = this.f98466g;
        j0Var.Eh(context, str, y0Var, a7Var.f97350e.N(), a7Var.f97350e.W());
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((fk2.f3) mVarC).gf(context2, this.f98465f.f355659d.field_feedId, (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 2, (8 & 32) != 0 ? false : false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
