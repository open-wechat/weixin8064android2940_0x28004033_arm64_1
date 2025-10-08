package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.f14;

/* loaded from: classes3.dex */
public final class hc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qd2.i0 f106859d;

    /* renamed from: e */
    public final /* synthetic */ jc f106860e;

    public hc(qd2.i0 i0Var, jc jcVar) {
        this.f106859d = i0Var;
        this.f106860e = jcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveBulkBuyBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.i0 i0Var = this.f106859d;
        wq4.la0 la0Var = (wq4.la0) i0Var.f335592v.getCustom(15);
        jc jcVar = this.f106860e;
        if (la0Var != null) {
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = jcVar.f107068d;
            f14 f14Var = new f14();
            f14Var.set(1, (FinderJumpInfo) la0Var.getCustom(8));
            dz0.pa.Mf((dz0.pa) mVarC, context, f14Var, null, null, 8, null);
        }
        jc.a(jcVar, i0Var.f335592v, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBulkBuyBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
