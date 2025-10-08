package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.view.FinderHomeTabFeedBackBubbleView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class df implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pf f97624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97625e;

    public df(pf pfVar, c75.s0 s0Var) {
        this.f97624d = pfVar;
        this.f97625e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$handleFeedBackBubble$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pf pfVar = this.f97624d;
        pfVar.getClass();
        FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView = pfVar.f98565q;
        if (finderHomeTabFeedBackBubbleView != null) {
            finderHomeTabFeedBackBubbleView.a("bubble_click");
        }
        c75.s0 s0Var = this.f97625e;
        if (s0Var != null) {
            pfVar.r(s0Var, true, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$handleFeedBackBubble$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
