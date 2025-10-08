package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class w6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f108814d;

    public w6(q7 q7Var) {
        this.f108814d = q7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q7 q7Var = this.f108814d;
        if (q7Var.f107942z.b()) {
            q7Var.f107942z.a();
        } else {
            q7Var.C1();
        }
        y62.q2 q2Var = (y62.q2) q7Var.T0(y62.q2.class);
        if (q2Var != null) {
            q2Var.N3(0, ((zd2.v0) q7Var.P0(zd2.v0.class)).f444195p, ((zd2.d4) q7Var.P0(zd2.d4.class)).T.f405538g, new v6(q7Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
