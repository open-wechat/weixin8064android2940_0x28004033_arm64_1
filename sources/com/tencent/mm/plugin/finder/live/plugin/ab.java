package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ab implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ cb f105959d;

    public ab(cb cbVar) {
        this.f105959d = cbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveBottomTipPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiveBottomSheetPanel.b(this.f105959d.f106212r, null, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBottomTipPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
