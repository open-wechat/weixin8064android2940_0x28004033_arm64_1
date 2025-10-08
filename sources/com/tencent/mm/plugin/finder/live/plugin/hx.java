package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class hx implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mx f106915d;

    public hx(mx mxVar) {
        this.f106915d = mxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMultiStreamBubblePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mx mxVar = this.f106915d;
        ((zd2.x6) mxVar.P0(zd2.x6.class)).f444332f.postValue(Boolean.TRUE);
        mxVar.u1();
        mxVar.v1();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMultiStreamBubblePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
