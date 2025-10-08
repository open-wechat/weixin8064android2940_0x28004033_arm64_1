package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderFavDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class kb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98181d;

    public kb(c75.s0 s0Var) {
        this.f98181d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshManagerFav$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f98181d;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        boolean z16 = !jm2.o.f281160e.c(baseFinderFeed.getFeedObject().getFeedObject());
        Context context = s0Var.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        FinderFavDrawer finderFavDrawer = activity != null ? (FinderFavDrawer) activity.findViewById(R.id.edy) : null;
        if (finderFavDrawer != null) {
            FinderItem feedObj = baseFinderFeed.getFeedObject();
            kotlin.jvm.internal.o.g(feedObj, "feedObj");
            if (!finderFavDrawer.q()) {
                finderFavDrawer.feedObj = feedObj;
                finderFavDrawer.r(true, true, 0);
            }
        }
        view.setTag(R.id.rku, Boolean.valueOf(z16));
        h12.u uVar = h12.j0.f258004e;
        view.announceForAccessibility(uVar.d(view, true));
        view.setContentDescription(uVar.d(view, false));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshManagerFav$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
