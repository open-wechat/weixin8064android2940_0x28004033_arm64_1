package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f104178d;

    public d9(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        this.f104178d = finderLiveCreateVisitorModeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveCreateVisitorModeUI$initLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveCreateVisitorModeUI.P;
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f104178d;
        finderLiveCreateVisitorModeUI.V6(false);
        String str = finderLiveCreateVisitorModeUI.F;
        if (str == null || str.length() == 0) {
            FinderLiveCreateVisitorModeUI.U6(finderLiveCreateVisitorModeUI);
        } else {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            im2.e0.f270956a.v(str, np2.c.e(finderLiveCreateVisitorModeUI), new c9(finderLiveCreateVisitorModeUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveCreateVisitorModeUI$initLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
