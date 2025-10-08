package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class dx implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fx f106443d;

    /* renamed from: e */
    public final /* synthetic */ qd2.x f106444e;

    public dx(fx fxVar, qd2.x xVar) {
        this.f106443d = fxVar;
        this.f106444e = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fx fxVar = this.f106443d;
        String str = fxVar.f106675i;
        StringBuilder sb6 = new StringBuilder("click to mp article,url:");
        qd2.x xVar = this.f106444e;
        sb6.append(xVar.f335645v.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        di5.l lVar = fxVar.f106673g;
        if (lVar != null) {
            lVar.invoke(xVar);
        }
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar = fxVar.f106671e;
        String string = xVar.f335645v.getString(3);
        if (string == null) {
            string = "";
        }
        w62.c.c(cVar, eVar, 5, 2, string, 0, null, 0, 0, null, 0, 1008, null);
        if (((zd2.v0) fxVar.f106671e.a(zd2.v0.class)).C4()) {
            aj0.c cVar2 = fxVar.f106672f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar2 instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar2 : null;
            if (k0Var != null && (tVar = (ul2.t) k0Var.getPlugin(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.b();
            }
        }
        kotlinx.coroutines.q2 q2Var = fxVar.f106678o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = fxVar.f106677n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (xVar.f335626g) {
            fxVar.f106678o = kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new ax(fxVar, null), 3, null);
            zd2.x0 x0Var = (zd2.x0) fxVar.f106671e.a(zd2.x0.class);
            new i62.s(x0Var.f444313m, x0Var.f444317q.getLong(0), 2, np2.c.e(fxVar.f106670d), ((zd2.x0) fxVar.f106671e.a(zd2.x0.class)).f444314n, xVar.f335625f, new com.tencent.mm.protobuf.g(xVar.f335645v.toByteArray()), null, null, null, 512, null).j().K(new cx(fxVar, xVar));
        } else {
            String string2 = xVar.f335645v.getString(3);
            if (string2 != null) {
                fx.a(fxVar, string2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
