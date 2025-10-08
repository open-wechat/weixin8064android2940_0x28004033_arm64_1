package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class c20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f111391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f111392e;

    public c20(k20 k20Var, ok1 ok1Var) {
        this.f111391d = k20Var;
        this.f111392e = ok1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$setupBottomSheetForNormalGameTeam$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ok1 ok1Var = this.f111392e;
        k20 k20Var = this.f111391d;
        k20Var.b(new b20(ok1Var, k20Var));
        k20Var.r();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$setupBottomSheetForNormalGameTeam$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
