package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.gk1;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class e20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f111647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f111648e;

    public e20(k20 k20Var, ok1 ok1Var) {
        this.f111647d = k20Var;
        this.f111648e = ok1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        qi qiVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$showJoinGameGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k20 k20Var = this.f111647d;
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar = (com.tencent.mm.plugin.finder.live.plugin.ci) k20Var.f112264c.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        if (ciVar != null && (qiVar = ciVar.f106240p) != null) {
            qiVar.a();
        }
        k20Var.l();
        ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).L2 = true;
        gk1 gk1Var = ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).f444216s2;
        ok1 ok1Var = this.f111648e;
        if (gk1Var != null) {
            k20.a(k20Var, ok1Var);
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).rd(k20Var.j(ok1Var != null ? ok1Var.getInteger(8) : 0, 18));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$showJoinGameGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
