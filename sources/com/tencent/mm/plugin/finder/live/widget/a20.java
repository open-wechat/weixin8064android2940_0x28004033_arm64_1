package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.gk1;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class a20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f111208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f111209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ok1 f111210f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gk1 f111211g;

    public a20(k20 k20Var, int i16, ok1 ok1Var, gk1 gk1Var) {
        this.f111208d = k20Var;
        this.f111209e = i16;
        this.f111210f = ok1Var;
        this.f111211g = gk1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$setupBottomSheetForNormalGameTeam$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ok1 ok1Var = this.f111210f;
        gk1 gk1Var = this.f111211g;
        k20 k20Var = this.f111208d;
        k20Var.b(new z10(k20Var, this.f111209e, ok1Var, gk1Var));
        k20Var.r();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$setupBottomSheetForNormalGameTeam$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
