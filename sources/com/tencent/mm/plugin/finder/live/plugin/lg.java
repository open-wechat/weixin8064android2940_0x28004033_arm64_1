package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class lg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f107327d;

    public lg(sg sgVar) {
        this.f107327d = sgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$membersGroupVisitorClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sg sgVar = this.f107327d;
        if (sgVar.y1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.A;
            yc2.i3 i3Var = yc2.i3.f433986e;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(1), null, 4, null);
        } else {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434140o, "", 0);
        }
        if (((zd2.v0) sgVar.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) sgVar.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(2018);
        }
        if (((zd2.x0) sgVar.P0(zd2.x0.class)).f4()) {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((yc2.p0) mVarC2).Ke(2, (24 & 2) != 0 ? null : null, (24 & 4) != 0 ? null : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        }
        aj0.c.e(sgVar.f108265p, aj0.b.X1, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$membersGroupVisitorClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
