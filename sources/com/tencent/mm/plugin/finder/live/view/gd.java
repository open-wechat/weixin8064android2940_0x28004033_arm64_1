package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLivingCardView f109977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f109978e;

    public gd(SimpleLivingCardView simpleLivingCardView, FinderItem finderItem) {
        this.f109977d = simpleLivingCardView;
        this.f109978e = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SimpleLivingCardView.a(this.f109977d, this.f109978e.getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
