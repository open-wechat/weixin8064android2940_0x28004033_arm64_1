package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.gv0;

/* loaded from: classes9.dex */
public final class ib implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePostSecurityUI f104397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gv0 f104398e;

    public ib(FinderLivePostSecurityUI finderLivePostSecurityUI, gv0 gv0Var) {
        this.f104397d = finderLivePostSecurityUI;
        this.f104398e = gv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSecurityUI$initContentView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLivePostSecurityUI finderLivePostSecurityUI = this.f104397d;
        String str = finderLivePostSecurityUI.f103603s;
        StringBuilder sb6 = new StringBuilder("appealView click, url = ");
        gv0 gv0Var = this.f104398e;
        sb6.append(gv0Var.getString(6));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434276b2, finderLivePostSecurityUI.W6("160"), null, "160", null, null, false, 116, null);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).mf("161", FinderLivePostSecurityUI.X6(finderLivePostSecurityUI, null, null, 3, null));
        String string = gv0Var.getString(6);
        if (string != null) {
            FinderLivePostSecurityUI.U6(finderLivePostSecurityUI, string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSecurityUI$initContentView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
