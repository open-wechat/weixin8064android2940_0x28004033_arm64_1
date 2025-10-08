package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.a72;

/* loaded from: classes2.dex */
public final class f00 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f100833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a72 f100834e;

    public f00(View view, a72 a72Var) {
        this.f100833d = view;
        this.f100834e = a72Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback$refreshHeader$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q22.d dVar = q22.d.f332549a;
        Context context = this.f100833d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dVar.a(context, this.f100834e, true, 5);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback$refreshHeader$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
