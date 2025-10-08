package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EasySimpleLivingCardView f109768d;

    /* renamed from: e */
    public final /* synthetic */ FinderItem f109769e;

    public a(EasySimpleLivingCardView easySimpleLivingCardView, FinderItem finderItem) {
        this.f109768d = easySimpleLivingCardView;
        this.f109769e = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/EasySimpleLivingCardView$renderView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EasySimpleLivingCardView easySimpleLivingCardView = this.f109768d;
        FinderItem finderItem = this.f109769e;
        easySimpleLivingCardView.b(finderItem);
        easySimpleLivingCardView.d(finderItem, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/EasySimpleLivingCardView$renderView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
