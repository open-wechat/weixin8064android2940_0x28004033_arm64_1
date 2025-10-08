package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class kn implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104490d;

    public kn(OccupyFinderUI39 occupyFinderUI39) {
        this.f104490d = occupyFinderUI39;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent(this.f104490d, (Class<?>) OccupyFinderUI40.class);
        OccupyFinderUI39 occupyFinderUI39 = this.f104490d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(occupyFinderUI39, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI39$initSearch$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        occupyFinderUI39.startActivity((Intent) arrayList.get(0));
        ie0.a.f(occupyFinderUI39, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI39$initSearch$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
