package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class nf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r62.i f107556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f107557e;

    public nf(r62.i iVar, qb2.fd fdVar) {
        this.f107556d = iVar;
        this.f107557e = fdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$updateBottomMsg$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVarE = this.f107556d.e(this.f107557e);
        if (lVarE != null) {
            kotlin.jvm.internal.o.d(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$updateBottomMsg$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
