package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class mz implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok1 f112551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oz f112552e;

    public mz(ok1 ok1Var, oz ozVar) {
        this.f112551d = ok1Var;
        this.f112552e = ozVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameEntranceWidget$mount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        ok1 ok1Var = this.f112551d;
        yc2.p0.sd(p0Var, 2, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
        oz ozVar = this.f112552e;
        if (((zd2.v0) ozVar.f112769f.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) ozVar.f112769f.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(2021);
        }
        ozVar.getClass();
        aj0.c.e(ozVar.f112768e, aj0.b.f3825v2, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameEntranceWidget$mount$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
