package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class w00 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f113490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f113491e;

    public w00(k20 k20Var, Runnable runnable) {
        this.f113490d = k20Var;
        this.f113491e = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$PayGameTeamLogic$setupForPaidAndJoinStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k20 k20Var = this.f113490d;
        k20Var.r();
        com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
        if (v1Var != null) {
            v1Var.o();
        }
        this.f113491e.run();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$PayGameTeamLogic$setupForPaidAndJoinStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
