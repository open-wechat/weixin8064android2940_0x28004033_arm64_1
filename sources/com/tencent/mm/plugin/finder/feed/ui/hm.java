package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.view.crit.LiveCritBuffAnimView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveCritBuffAnimView f104376d;

    public hm(LiveCritBuffAnimView liveCritBuffAnimView) {
        this.f104376d = liveCritBuffAnimView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI27$buffAnimText$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f104376d.a("test");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI27$buffAnimText$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
