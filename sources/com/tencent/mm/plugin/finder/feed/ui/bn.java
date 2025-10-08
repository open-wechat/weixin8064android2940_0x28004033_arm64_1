package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.FinderCreateContactUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class bn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI34 f103984d;

    public bn(OccupyFinderUI34 occupyFinderUI34) {
        this.f103984d = occupyFinderUI34;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34$refreshInfoLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_router_to_profile", false);
        intent.putExtra("key_create_scene", 5);
        OccupyFinderUI34 occupyFinderUI34 = this.f103984d;
        intent.setClass(occupyFinderUI34.getContext(), FinderCreateContactUI.class);
        occupyFinderUI34.getContext().startActivityForResult(intent, 1000085);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34$refreshInfoLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
