package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import wq4.lg1;

/* loaded from: classes3.dex */
public final class ng0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rg0 f107563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107564e;

    public ng0(rg0 rg0Var, ViewGroup viewGroup) {
        this.f107563d = rg0Var;
        this.f107564e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rg0 rg0Var = this.f107563d;
        if (rg0Var.f108106w == null) {
            Context context = this.f107564e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            rg0Var.f108106w = new oc2.k(context, rg0Var.f108105v, rg0Var);
        }
        oc2.k kVar = rg0Var.f108106w;
        if (kVar != null) {
            kVar.u();
        }
        rg0Var.s1();
        lg1 lg1Var = rg0Var.f108100q;
        boolean z16 = false;
        if (lg1Var != null && qb2.q.a(lg1Var)) {
            z16 = true;
        }
        lg1 lg1Var2 = rg0Var.f108100q;
        String string = lg1Var2 != null ? lg1Var2.getString(1) : null;
        if (string == null) {
            string = "";
        }
        rg0Var.t1(2, z16, string);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.a3[] a3VarArr = yc2.a3.f433734d;
        p0Var.df(1);
        if (((zd2.v0) rg0Var.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) rg0Var.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(2024);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
