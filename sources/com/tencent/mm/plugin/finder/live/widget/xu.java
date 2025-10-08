package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class xu implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bv f113653d;

    public xu(bv bvVar) {
        this.f113653d = bvVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv bvVar = this.f113653d;
        di5.a aVar = bvVar.f111368d;
        if (aVar != null) {
            aVar.invoke();
        }
        bvVar.f111366b.f4(-1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
