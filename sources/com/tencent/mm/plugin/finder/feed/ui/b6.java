package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader;
import wq4.al2;

/* loaded from: classes2.dex */
public final class b6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHotWordFeedUI f103960d;

    public b6(FinderHotWordFeedUI finderHotWordFeedUI) {
        this.f103960d = finderHotWordFeedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderHotWordFeedUI.f103494t;
        FinderHotWordFeedUI finderHotWordFeedUI = this.f103960d;
        finderHotWordFeedUI.finish();
        rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i17 = rz.p.S0;
        long j16 = rz.o.f350844c;
        long j17 = jCurrentTimeMillis - j16;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        FinderHotWordFeedLoader finderHotWordFeedLoader = finderHotWordFeedUI.f103497s;
        if (finderHotWordFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        al2 contextObj = finderHotWordFeedLoader.getContextObj();
        if (contextObj == null || (string = contextObj.getString(2)) == null) {
            string = "";
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE = ay1.c.g().e();
        ux1.j[] jVarArr = ux1.j.f376747d;
        FinderHotWordFeedLoader finderHotWordFeedLoader2 = finderHotWordFeedUI.f103497s;
        if (finderHotWordFeedLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        al2 contextObj2 = finderHotWordFeedLoader2.getContextObj();
        if (contextObj2 == null || (string2 = contextObj2.getString(1)) == null) {
            string2 = "";
        }
        ((qz.k) pVar).aa(new vx1.g(strYa, "FinderHotWordFeedUI", j17, j16, jCurrentTimeMillis2, string, strE, 1, false, rz.m.f350841a, null, string2, false, 0, false, 0, 0, null, 259328, null));
        return true;
    }
}
