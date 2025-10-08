package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q4 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98619d;

    public q4(c75.s0 s0Var) {
        this.f98619d = s0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$onCreateViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        boolean zPerformLongClick = this.f98619d.itemView.performLongClick();
        ie0.a.i(zPerformLongClick, this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$onCreateViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zPerformLongClick;
    }
}
