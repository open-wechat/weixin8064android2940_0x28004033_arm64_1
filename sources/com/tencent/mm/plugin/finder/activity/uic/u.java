package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;
import com.tencent.mm.plugin.finder.view.w2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f96462d;

    public u(w2 w2Var) {
        this.f96462d = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityParticipateUIC$showAccountBottomSheet$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f96462d.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityParticipateUIC$showAccountBottomSheet$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
