package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class nv implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rv f107651d;

    /* renamed from: e */
    public final /* synthetic */ qd2.a0 f107652e;

    public nv(rv rvVar, qd2.a0 a0Var) {
        this.f107651d = rvVar;
        this.f107652e = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w62.c cVar = w62.c.f389175a;
        rv rvVar = this.f107651d;
        tb2.e eVar = rvVar.f108177e;
        qd2.a0 a0Var = this.f107652e;
        w62.c.c(cVar, eVar, 5, 10, String.valueOf(a0Var.f335623d), 0, null, 0, 0, null, 0, 1008, null);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) a0Var.f335567v.getCustom(2);
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context context = rvVar.f108181i.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        di5.l lVar = rvVar.f108178f;
        if (lVar != null) {
            lVar.invoke(a0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
