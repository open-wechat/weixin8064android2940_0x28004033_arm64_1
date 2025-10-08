package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.ag2;

/* loaded from: classes3.dex */
public final class i20 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l20 f106950d;

    /* renamed from: e */
    public final /* synthetic */ qd2.c0 f106951e;

    public i20(l20 l20Var, qd2.c0 c0Var) {
        this.f106950d = l20Var;
        this.f106951e = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l20 l20Var = this.f106950d;
        Context context = l20Var.f107256d;
        qd2.c0 c0Var = this.f106951e;
        ag2 item = c0Var.f335572v;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Wd(context, null, null, item, true);
        di5.l lVar = l20Var.f107259g;
        if (lVar != null) {
            lVar.invoke(c0Var);
        }
        w62.c.c(w62.c.f389175a, l20Var.f107257e, 5, 15, ah0.v.t(md2.k4.f304092a.f0(c0Var.f335572v)), 0, null, 0, 4, null, 0, j61.w0.CTRL_INDEX, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePayVideoListBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
