package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117761d;

    public l3(b4 b4Var) {
        this.f117761d = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$updateEmptySection$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f117761d.A;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$updateEmptySection$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
