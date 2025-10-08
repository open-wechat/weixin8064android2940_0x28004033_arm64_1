package com.tencent.mm.plugin.finder.live.wish.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f113857d;

    public j(w wVar) {
        this.f113857d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$initInnerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f113857d;
        w.e(wVar, new i(wVar, view));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$initInnerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
