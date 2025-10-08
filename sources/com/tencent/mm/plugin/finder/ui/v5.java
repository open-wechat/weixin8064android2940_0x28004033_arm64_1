package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.search.FinderFansSearchUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class v5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f122177d;

    public v5(FinderFansListUI finderFansListUI) {
        this.f122177d = finderFansListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Intent intent = new Intent();
        j0Var.getClass();
        FinderFansListUI context = this.f122177d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.search.k4.f118309c = null;
        intent.setClass(context, FinderFansSearchUI.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFansSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFansSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
