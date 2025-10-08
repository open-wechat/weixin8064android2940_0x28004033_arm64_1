package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zs implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f99427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f99428e;

    public zs(di5.l lVar, int i16) {
        this.f99427d = lVar;
        this.f99428e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileUIMediaLiveViewHolder$bindMedia$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f99427d.invoke(Integer.valueOf(this.f99428e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileUIMediaLiveViewHolder$bindMedia$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
