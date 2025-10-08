package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.er1;
import wq4.mo4;

/* loaded from: classes3.dex */
public final class vi0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wi0 f108710d;

    /* renamed from: e */
    public final /* synthetic */ qd2.z f108711e;

    public vi0(wi0 wi0Var, qd2.z zVar) {
        this.f108710d = wi0Var;
        this.f108711e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wi0 wi0Var = this.f108710d;
        di5.l lVar = wi0Var.f108878g;
        qd2.z zVar = this.f108711e;
        if (lVar != null) {
            lVar.invoke(zVar);
        }
        rg0.j1.d().a(r41.e.CTRL_INDEX, wi0Var);
        String string = zVar.f335647v.getString(3);
        com.tencent.mm.sdk.platformtools.m2.j(wi0Var.f108880i, "click to see wecom : " + string, null);
        if (md2.j4.f304079a.E()) {
            ViewGroup viewGroup = wi0Var.f108881m;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            tw4.u7.makeText(viewGroup.getContext(), "contactid:" + string, 0).show();
        }
        com.tencent.mm.sdk.platformtools.m2.j(wi0Var.f108880i, "wecomBubble clicke joinLiveTraceBuff = " + ((zd2.v0) wi0Var.f108876e.a(zd2.v0.class)).f444215s1, null);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
        mo4 mo4Var = new mo4();
        mo4Var.f405054e = ((zd2.v0) wi0Var.f108876e.a(zd2.v0.class)).f444185n;
        mo4Var.f405053d = 2;
        tb2.e eVar = wi0Var.f108876e;
        mo4Var.f405055f = ((zd2.v0) eVar.a(zd2.v0.class)).f444215s1;
        er1 er1Var = new er1();
        er1Var.set(0, ((zd2.v0) eVar.a(zd2.v0.class)).f444215s1);
        er1Var.set(1, zVar.f335636t);
        byte[] bArrEncode = Base64.encode(er1Var.toByteArray(), 2);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        mo4Var.f405056g = new String(bArrEncode, wk5.c.f393260a);
        ((n60.k) b0Var).getClass();
        s1VarD.g(new ox0.e0(string, true, mo4Var));
        Context context = wi0Var.f108875d;
        wi0Var.f108882n = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.ggd), true, 3, null);
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar2 = wi0Var.f108876e;
        String string2 = zVar.f335647v.getString(3);
        if (string2 == null) {
            string2 = "";
        }
        w62.c.c(cVar, eVar2, 5, 3, string2, 0, null, 0, 0, null, 0, 1008, null);
        if (((zd2.v0) wi0Var.f108876e.a(zd2.v0.class)).C4()) {
            aj0.c cVar2 = wi0Var.f108877f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar2 instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar2 : null;
            if (k0Var != null && (tVar = (ul2.t) k0Var.getPlugin(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
