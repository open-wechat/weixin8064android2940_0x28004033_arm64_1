package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f117625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f117626e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f117627f;

    public b3(v2 v2Var, n3 n3Var, b4 b4Var) {
        this.f117625d = v2Var;
        this.f117626e = n3Var;
        this.f117627f = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new a3(this.f117625d, this.f117626e, this.f117627f, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
